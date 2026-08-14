
package HospitalManagement.database;
import HospitalManagement.model.Appointment;
import HospitalManagement.model.Bill;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class BillDAO{
    private static final String INSERT_BILL = "INSERT INTO bills ("
                                            + "appointment_id, amount, paid)"
                                            + " VALUES (?, ?, ?);";

private BillDAO(){
}
public static boolean insertBill(Bill bill){
    if(bill == null || bill.getAppointment() == null){
        return false;
    }
    int appointmentId = AppointmentDAO.findAppointmentId(
            bill.getAppointment()
    );
    if(appointmentId <= 0){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(INSERT_BILL)){
        preparedStatement.setInt(1,appointmentId);
        preparedStatement.setDouble(2,bill.getAmount());
        preparedStatement.setInt(3,bill.isPaid() ? 1 : 0);
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Bill could not be inserted: " + exception.getMessage());
        return false;
    }
}
private static final String SELECT_BILL_BY_APPOINTMENT_ID =
        "SELECT bill_id, appointment_id, amount, paid "
      + "FROM bills WHERE appointment_id = ?;";

public static BillRecord findBillByAppointmentId(int appointmentId){
    if(appointmentId <= 0){
        return null;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BILL_BY_APPOINTMENT_ID)){
        preparedStatement.setInt(1,appointmentId);
        try(ResultSet resultSet = preparedStatement.executeQuery()){
            if(resultSet.next()){
                int billId = resultSet.getInt("bill_id");
                double amount = resultSet.getDouble("amount");
                boolean paid = resultSet.getInt("paid") == 1;
                return new BillRecord(billId,appointmentId,amount,paid);
            }
        }
    } catch(SQLException exception){
        System.out.println("Bill could not be read: " + exception.getMessage()
        );
    }
    return null;
}
private static final String SELECT_ALL_BILLS =
        "SELECT bill_id, appointment_id, amount, paid "
      + "FROM bills ORDER BY bill_id;";

public static List<BillRecord> findAllBills(){
    List<BillRecord> bills = new ArrayList<>();
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_BILLS);
        ResultSet resultSet = preparedStatement.executeQuery()){
        while(resultSet.next()){
            BillRecord billRecord = new BillRecord(
                    resultSet.getInt("bill_id"),
                    resultSet.getInt("appointment_id"),
                    resultSet.getDouble("amount"),
                    resultSet.getInt("paid") == 1
            );
            bills.add(billRecord);
        }
    }
    catch(SQLException exception){
        System.out.println("Bills could not be read: " + exception.getMessage());
    }
    return bills;
}
private static final String MARK_BILL_AS_PAID =
        "UPDATE bills SET paid = 1 "
      + "WHERE appointment_id = ? AND paid = 0;";

public static boolean markBillAsPaid(int appointmentId){
    if(appointmentId <= 0){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(MARK_BILL_AS_PAID)){
        preparedStatement.setInt(1,appointmentId);
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Bill could not be marked as paid: " + exception.getMessage()
        );
        return false;
    }
}
}