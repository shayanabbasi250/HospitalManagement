
package HospitalManagement.database;
import HospitalManagement.model.Doctor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
public class DoctorDAO{
    private static final String INSERT_DOCTOR = "INSERT INTO doctors ("
                                               + "national_code, first_name, last_name, age, "
                                               + "phone_number, specialization, visit_price, "
                                               + "daily_appointment_capacity, shift_start, shift_end"
                                               + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";

private DoctorDAO(){
}
public static boolean insertDoctor(Doctor doctor){
    if(doctor == null){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(INSERT_DOCTOR)){
        preparedStatement.setString(1,doctor.getNationalCode());
        preparedStatement.setString(2,doctor.getFirstName());
        preparedStatement.setString(3,doctor.getLastName());
        preparedStatement.setInt(4,doctor.getAge());
        preparedStatement.setString(5,doctor.getPhoneNumber());
        preparedStatement.setString(6,doctor.getSpecialization());
        preparedStatement.setDouble(7,doctor.getVisitPrice());
        preparedStatement.setInt(8,doctor.getDailyAppointmentCapacity());
        preparedStatement.setString(9,doctor.getShiftStart().toString());
        preparedStatement.setString(10,doctor.getShiftEnd().toString());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Doctor could not be inserted: " + exception.getMessage());
        return false;
    }
}
private static final String SELECT_DOCTOR_BY_NATIONAL_CODE = "SELECT national_code, first_name, "
                                                           + "last_name, age, phone_number, "
                                                           + "specialization, visit_price, "
                                                           + "daily_appointment_capacity, shift_start, shift_end "
                                                           + "FROM doctors WHERE national_code = ?;";

public static Doctor findDoctorByNationalCode(String nationalCode){
    if(nationalCode == null || nationalCode.trim().isEmpty()){
        return null;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_DOCTOR_BY_NATIONAL_CODE)){
        preparedStatement.setString(1,nationalCode.trim());
        try(ResultSet resultSet = preparedStatement.executeQuery()){
            if(resultSet.next()){
                LocalTime shiftStart = LocalTime.parse(resultSet.getString("shift_start"));
                LocalTime shiftEnd = LocalTime.parse(resultSet.getString("shift_end"));
                return new Doctor(
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("national_code"),
                        resultSet.getInt("age"),
                        resultSet.getString("phone_number"),
                        resultSet.getString("specialization"),
                        resultSet.getDouble("visit_price"),
                        resultSet.getInt("daily_appointment_capacity"),
                        shiftStart,
                        shiftEnd
                );
            }
        }
    } catch(SQLException exception){
        System.out.println("Doctor could not be read: " + exception.getMessage());
    }
    return null;
}
private static final String SELECT_ALL_DOCTORS = "SELECT national_code, first_name, last_name, "
                                               + "age, phone_number, specialization, visit_price, "
                                               + "daily_appointment_capacity, shift_start, shift_end "
                                               + "FROM doctors ORDER BY last_name, first_name;";

public static List<Doctor> findAllDoctors(){
    List<Doctor> doctors = new ArrayList<>();
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_DOCTORS);
        ResultSet resultSet = preparedStatement.executeQuery()){
        while(resultSet.next()){
            LocalTime shiftStart = LocalTime.parse(resultSet.getString("shift_start"));
            LocalTime shiftEnd = LocalTime.parse(resultSet.getString("shift_end"));
            Doctor doctor = new Doctor(
                    resultSet.getString("first_name"),
                    resultSet.getString("last_name"),
                    resultSet.getString("national_code"),
                    resultSet.getInt("age"),
                    resultSet.getString("phone_number"),
                    resultSet.getString("specialization"),
                    resultSet.getDouble("visit_price"),
                    resultSet.getInt("daily_appointment_capacity"),
                    shiftStart,
                    shiftEnd
            );
            doctors.add(doctor);
        }
    } catch(SQLException exception){
        System.out.println("Doctors could not be read: " + exception.getMessage());
    }
    return doctors;
}
private static final String UPDATE_DOCTOR = "UPDATE doctors SET first_name = ?, "
                                           + "last_name = ?, age = ?, phone_number = ?, "
                                           + "specialization = ?, visit_price = ?, "
                                           + "daily_appointment_capacity = ?, shift_start = ?, "
                                           + "shift_end = ? WHERE national_code = ?;";

public static boolean updateDoctor(Doctor doctor){
    if(doctor == null){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_DOCTOR)){
        preparedStatement.setString(1,doctor.getFirstName());
        preparedStatement.setString(2,doctor.getLastName());
        preparedStatement.setInt(3,doctor.getAge());
        preparedStatement.setString(4,doctor.getPhoneNumber());
        preparedStatement.setString(5,doctor.getSpecialization());
        preparedStatement.setDouble(6,doctor.getVisitPrice());
        preparedStatement.setInt(7,doctor.getDailyAppointmentCapacity());
        preparedStatement.setString(8,doctor.getShiftStart().toString());
        preparedStatement.setString(9,doctor.getShiftEnd().toString());
        preparedStatement.setString(10,doctor.getNationalCode());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Doctor could not be updated: " + exception.getMessage());
        return false;
    }
}
private static final String DELETE_DOCTOR = "DELETE FROM doctors WHERE national_code = ?;";

public static boolean deleteDoctorByNationalCode(String nationalCode){
    if(nationalCode == null || nationalCode.trim().isEmpty()){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(DELETE_DOCTOR)){
        preparedStatement.setString(1,nationalCode.trim());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Doctor could not be deleted: " + exception.getMessage());
        return false;
    }
}
}