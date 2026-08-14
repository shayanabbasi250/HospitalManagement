
package HospitalManagement.main;
import HospitalManagement.database.DatabaseInitializer;
import HospitalManagement.database.HospitalLoader;
import HospitalManagement.model.Hospital;
import HospitalManagement.ui.HospitalMainFrame;
import java.util.TimeZone;
import javax.swing.SwingUtilities;
public class HospitalManagement{
public static void main(String[] args){
    TimeZone.setDefault(TimeZone.getTimeZone("GMT+03:30"));
    if(!DatabaseInitializer.initializeDatabase()){
        System.out.println("Program could not start because database initialization failed.");
        return;
    }
    double initialBudget = 10000000;
    int initialCapacity = 100;
    double initialEmergencyCost = 50000;
    Hospital hospital = HospitalLoader.loadHospital(initialBudget,initialCapacity,initialEmergencyCost);
    SwingUtilities.invokeLater(() -> {
        HospitalMainFrame frame = new HospitalMainFrame(hospital);
        frame.setVisible(true);});
}
/*public static void check(String testName, boolean actual, boolean expected){
    if(actual == expected)
        System.out.println(testName + ": PASS");
    else
        System.out.println(testName + ": FAIL" + " | expected: " + expected + " | actual: " + actual);
}*/
}
