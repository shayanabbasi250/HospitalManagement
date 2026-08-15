
package HospitalManagement.database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import HospitalManagement.model.Appointment;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
public class AppointmentDAO {
    private static final String INSERT_APPOINTMENT = "INSERT INTO appointments ("
                                                    + "patient_national_code, doctor_national_code, "
                                                    + "appointment_date, appointment_time, completed, "
                                                    + "cancelled, booking_cost) VALUES (?,?,?,?,?,?,?);";
private AppointmentDAO(){
}
public static boolean insertAppointment(Appointment appointment){
    if(appointment == null || appointment.getDoctor() == null ||appointment.getPatient() == null
        || appointment.getDate() == null || appointment.getTime() == null){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(INSERT_APPOINTMENT)){
        preparedStatement.setString(1, appointment.getPatient().getNationalCode());
        preparedStatement.setString(2, appointment.getDoctor().getNationalCode());
        preparedStatement.setString(3, appointment.getDate().toString());
        preparedStatement.setString(4, appointment.getTime().toString());
        preparedStatement.setInt(5, appointment.isCompleted() ? 1 : 0);
        preparedStatement.setInt(6, appointment.isCancelled() ? 1 : 0);
        preparedStatement.setDouble(7, appointment.getBookingCost());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    } catch(SQLException exception){
        System.out.println("Appointment could not be inserted: " + exception.getMessage());
        return false;
    }
}
    private static final String SELECT_APPOINTMENT_ID = "SELECT appointment_id FROM appointments "
                                                       + "WHERE patient_national_code = ? AND doctor_national_code = ? "
                                                       + "AND appointment_date = ? AND appointment_time = ?;";
public static int findAppointmentId(Appointment appointment){
    if(appointment == null || appointment.getDoctor() == null ||appointment.getPatient() == null
        || appointment.getDate() == null || appointment.getTime() == null){
        return -1;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_APPOINTMENT_ID)){
        preparedStatement.setString(1, appointment.getPatient().getNationalCode());
        preparedStatement.setString(2, appointment.getDoctor().getNationalCode());
        preparedStatement.setString(3, appointment.getDate().toString());
        preparedStatement.setString(4, appointment.getTime().toString());
        try(ResultSet resultSet = preparedStatement.executeQuery()){
            if(resultSet.next()){
                return resultSet.getInt("appointment_id");
            }
        }
    } catch(SQLException exception){
        System.out.println("Appointment ID could not be read: " + exception.getMessage());
    }
    return -1; //if appointment not found and for database error.
}
    private static final String COMPLETE_APPOINTMENT = "UPDATE appointments SET completed = 1 "
                                                      + "WHERE appointment_id = ? AND completed = 0 AND cancelled = 0;";
public static boolean completeAppointment(int appointmentId){
    if(appointmentId <= 0){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(COMPLETE_APPOINTMENT)){
        preparedStatement.setInt(1, appointmentId);
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    } catch(SQLException exception){
        System.out.println("Appointment could not be completed: " + exception.getMessage());
    }
    return false;
}
    private static final String CANCEL_APPOINTMENT = "UPDATE appointments SET cancelled = 1 "
                                                    + "WHERE appointment_id = ? AND completed = 0 AND cancelled = 0;";
public static boolean cancelAppointment(int appointmentId){
    if(appointmentId <= 0){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(CANCEL_APPOINTMENT)){
        preparedStatement.setInt(1, appointmentId);
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    } catch(SQLException exception){
        System.out.println("Appointment could not be cancelled: " + exception.getMessage());
    }
    return false;
}
    private static final String SELECT_ALL_APPOINTMENTS = "SELECT appointment_id, "
                                                        + "patient_national_code, "
                                                        + "doctor_national_code, "
                                                        + "appointment_date, "
                                                        + "appointment_time, "
                                                        + "completed, "
                                                        + "cancelled, "
                                                        + "booking_cost "
                                                        + "FROM appointments "
                                                        + "ORDER BY appointment_date, appointment_time;";
public static List<AppointmentRecord> findAllAppointments(){
    List<AppointmentRecord> appointments = new ArrayList<>();
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_APPOINTMENTS);
        ResultSet resultSet = preparedStatement.executeQuery()){
        while(resultSet.next()){
            int appointmentId = resultSet.getInt("appointment_id");
            String patientNationalCode = resultSet.getString("patient_national_code");
            String doctorNationalCode = resultSet.getString("doctor_national_code");
            LocalDate appointmentDate = LocalDate.parse(resultSet.getString("appointment_date"));
            LocalTime appointmentTime = LocalTime.parse(resultSet.getString("appointment_time"));
            boolean completed = resultSet.getInt("completed") == 1;
            boolean cancelled = resultSet.getInt("cancelled") == 1;
            double bookingCost = resultSet.getDouble("booking_cost");
            AppointmentRecord appointment = new AppointmentRecord(appointmentId,patientNationalCode,doctorNationalCode
                                                                  ,appointmentDate,appointmentTime,completed,cancelled,bookingCost);
            appointments.add(appointment);
        }
    } catch(SQLException exception){
        System.out.println("Appointmentts could not be read: " + exception.getMessage());
    }
    return appointments;
}
private static final String UPDATE_APPOINTMENT_TIME =
        "UPDATE appointments SET appointment_time = ? "
      + "WHERE appointment_id = ?;";

public static boolean updateAppointmentTime(int appointmentId,LocalTime newTime){
    if(appointmentId <= 0 || newTime == null)
        return false;
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_APPOINTMENT_TIME)){
        preparedStatement.setString(1,newTime.toString());
        preparedStatement.setInt(2,appointmentId);
        return preparedStatement.executeUpdate() == 1;
    }
    catch(SQLException exception){
        System.out.println("Appointment time could not be updated: " + exception.getMessage());
        return false;
    }
}
}
