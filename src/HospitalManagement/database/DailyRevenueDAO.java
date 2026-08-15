
package HospitalManagement.database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class DailyRevenueDAO {
    private static final String ADD_REVENUE = "INSERT INTO daily_revenue ("
                                             + "revenue_date, total_revenue)"
                                             + " VALUES (?, ?) ON CONFLICT(revenue_date)"
                                             + " DO UPDATE SET total_revenue = total_revenue"
                                             + " + excluded.total_revenue;";
private DailyRevenueDAO(){
}
public static boolean addRevenue(LocalDate revenueDate, double amount){
    if(revenueDate == null || amount <= 0){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(ADD_REVENUE)){
        preparedStatement.setString(1, revenueDate.toString());
        preparedStatement.setDouble(2, amount);
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    } catch(SQLException exception){
        System.out.println("Revenue could not be added" + exception.getMessage());
    }
        return false;
}
    private static final String SELECT_REVENUE_BY_DATE = "SELECT total_revenue FROM "
                                                        + "daily_revenue WHERE revenue_date = ?;";
public static double findRevenueByDate(LocalDate revenueDate){
    if(revenueDate == null){
        return -1;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_REVENUE_BY_DATE)){
        preparedStatement.setString(1, revenueDate.toString());
        try(ResultSet resultSet = preparedStatement.executeQuery()){
            if(resultSet.next()){
                return resultSet.getDouble("total_revenue");
            }
        }
    } catch(SQLException exception){
        System.out.println("Revenue could not be read" + exception.getMessage());
    }
    return -1;
}
    private static final String SELECT_ALL_REVENUES = "SELECT revenue_date, total_revenue "
                                                     + "FROM daily_revenue ORDER BY revenue_date;";
public static List<DailyRevenueRecord> findAllRevenues(){
    List<DailyRevenueRecord> revenues = new ArrayList<>();
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_REVENUES);
        ResultSet resultSet = preparedStatement.executeQuery()){
        while(resultSet.next()){
            LocalDate revenueDate = LocalDate.parse(resultSet.getString("revenue_date"));
            double totalRevenue = resultSet.getDouble("total_revenue");
            DailyRevenueRecord revenueRecord = new DailyRevenueRecord(revenueDate, totalRevenue);
            revenues.add(revenueRecord);}
        } catch(SQLException exception){
                System.out.println("Daily revenues could not be read: " + exception.getMessage());
                }
    return revenues;
    }
    private static final String SELECT_TOTAL_REVENUE = "SELECT SUM(total_revenue) AS total "
                                                      + "FROM daily_revenue;";
public static double findTotalRevenue(){
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_TOTAL_REVENUE);
        ResultSet resultSet = preparedStatement.executeQuery()){
        if(resultSet.next()){
            return resultSet.getDouble("total");
        }
    } catch(SQLException exception){
        System.out.println("Total revenue could not be read: " + exception.getMessage());
    }
    return -1;
}
}

