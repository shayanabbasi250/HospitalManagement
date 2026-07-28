
package HospitalManagement.util;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
public class Logger {
    
    public static void info(String message){
        writeLog("INFO", message);
    }
    public static void warning(String message){
        writeLog("WARNING", message);
    }
    public static void error(String message){
        writeLog("ERROR", message);
    }
    private static void writeLog(String level, String message){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("hospital_log.txt",true))){
            String logMessage = LocalDateTime.now() +" | " + level + " | " + message;
            writer.write(logMessage);
            writer.newLine();
        }
catch(IOException e){
    e.printStackTrace();
    }
}
}