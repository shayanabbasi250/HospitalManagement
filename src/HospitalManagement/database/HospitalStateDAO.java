
package HospitalManagement.database;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
public class HospitalStateDAO{
    private static final String SAVE_STATE = "INSERT INTO hospital_state "
                                            + "(state_id,budget,capacity,emergency_cost) "
                                            + "VALUES (1,?,?,?) "
                                            + "ON CONFLICT(state_id) DO UPDATE SET "
                                            + "budget = excluded.budget, "
                                            + "capacity = excluded.capacity, "
                                            + "emergency_cost = excluded.emergency_cost;";

    private static final String SELECT_STATE = "SELECT budget,capacity,emergency_cost "
                                              + "FROM hospital_state WHERE state_id = 1;";

private HospitalStateDAO(){
}
public static boolean saveState(double budget,int capacity,double emergencyCost){
    if(budget < 0 || capacity <= 0 || emergencyCost < 0){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SAVE_STATE)){
        preparedStatement.setDouble(1,budget);
        preparedStatement.setInt(2,capacity);
        preparedStatement.setDouble(3,emergencyCost);
        return preparedStatement.executeUpdate() == 1;
    } catch(SQLException exception){
        System.out.println("Hospital state could not be saved: " + exception.getMessage());
            return false;
    }
}
public static HospitalStateRecord loadState(){
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_STATE);
        ResultSet resultSet = preparedStatement.executeQuery()){
        if(resultSet.next()){
            return new HospitalStateRecord(resultSet.getDouble("budget"),resultSet.getInt("capacity"),resultSet.getDouble("emergency_cost"));
        }
    } catch(SQLException exception){
        System.out.println("Hospital state could not be read: " + exception.getMessage());
    }
    return null;
}
}