
package HospitalManagement.database;
import java.time.LocalDate;
public class DailyRevenueRecord {
    private final LocalDate revenueDate;
    private final double totalRevenue;
public DailyRevenueRecord(LocalDate revenueDate, double totalRevenue){
    this.revenueDate = revenueDate;
    this.totalRevenue = totalRevenue;
}
public LocalDate getRevenueDate(){
    return revenueDate;
}
public double getTotalRevenue(){
    return totalRevenue;
}
public String showInfo(){
    return "Revenue date: " + revenueDate + "\nTotal revenue: " + totalRevenue;
}
}
