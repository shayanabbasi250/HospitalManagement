
package HospitalManagement.database;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
public class DatabaseInitializer {
private static final String CREATE_PATIENTS_TABLE = "CREATE TABLE IF NOT EXISTS patients ("
                                                  + "national_code TEXT PRIMARY KEY, "
                                                  + "first_name TEXT NOT NULL, "
                                                  + "last_name TEXT NOT NULL, "
                                                  + "age INTEGER NOT NULL CHECK(age BETWEEN 1 AND 120), "
                                                  + "phone_number TEXT NOT NULL, "
                                                  + "file_number TEXT NOT NULL UNIQUE, "
                                                  + "balance REAL NOT NULL DEFAULT 0 CHECK(balance>=0), "
                                                  + "emergency INTEGER NOT NULL DEFAULT 0 "
                                                  + "CHECK(emergency IN (0,1))" + ");";
private DatabaseInitializer(){
}
public static boolean initializeDatabase(){
    try(Connection connection = DatabaseConnection.connect();
        Statement statement = connection.createStatement()){
        statement.executeUpdate(CREATE_PATIENTS_TABLE);
        statement.executeUpdate(CREATE_DOCTORS_TABLE);
        statement.executeUpdate(CREATE_DEPARTMENTS_TABLE);
        statement.executeUpdate(CREATE_DEPARTMENT_DOCTORS_TABLE);
        statement.executeUpdate(CREATE_DEPARTMENT_PATIENTS_TABLE);
        statement.executeUpdate(CREATE_APPOINTMENTS_TABLE);
        statement.executeUpdate(CREATE_BILLS_TABLE);
        statement.executeUpdate(CREATE_DAILY_REVENUE_TABLE);
        statement.executeUpdate(CREATE_HOSPITAL_STATE_TABLE);
        System.out.println("Database initializied successfully.");
        return true;}
    catch(SQLException exception){
        System.out.println("Database initialization failed: " + exception.getMessage());
        return false;}
}
private static final String CREATE_APPOINTMENTS_TABLE = "CREATE TABLE IF NOT EXISTS appointments ("
                                                       + "appointment_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                                                       + "patient_national_code TEXT NOT NULL, "
                                                       + "doctor_national_code TEXT NOT NULL, "
                                                       + "appointment_date TEXT NOT NULL, "
                                                       + "appointment_time TEXT NOT NULL, "
                                                       + "completed INTEGER NOT NULL DEFAULT 0 CHECK(completed IN(0,1)), "
                                                       + "cancelled INTEGER NOT NULL DEFAULT 0 CHECK(cancelled IN(0,1)), "
                                                       + "booking_cost REAL NOT NULL CHECK(booking_cost >= 0), "
                                                       + "CHECK(NOT(completed = 1 AND cancelled = 1)), "
                                                       + "UNIQUE(patient_national_code,doctor_national_code,"
                                                       + "appointment_date,appointment_time));";

private static final String CREATE_DAILY_REVENUE_TABLE = "CREATE TABLE IF NOT EXISTS daily_revenue("
                                                       + "revenue_date TEXT PRIMARY KEY, total_revenue REAL NOT NULL "
                                                       + "DEFAULT 0 CHECK(total_revenue >= 0));";

private static final String CREATE_DOCTORS_TABLE = "CREATE TABLE IF NOT EXISTS doctors ("
                                                 + "national_code TEXT PRIMARY KEY, "
                                                 + "first_name TEXT NOT NULL, "
                                                 + "last_name TEXT NOT NULL, "
                                                 + "age INTEGER NOT NULL CHECK(age BETWEEN 1 AND 120), "
                                                 + "phone_number TEXT NOT NULL, "
                                                 + "specialization TEXT NOT NULL, "
                                                 + "visit_price REAL NOT NULL CHECK(visit_price > 0), "
                                                 + "daily_appointment_capacity INTEGER NOT NULL "
                                                 + "CHECK(daily_appointment_capacity > 0), "
                                                 + "shift_start TEXT NOT NULL, "
                                                 + "shift_end TEXT NOT NULL);";

private static final String CREATE_DEPARTMENTS_TABLE = "CREATE TABLE IF NOT EXISTS departments ("
                                                     + "name TEXT PRIMARY KEY, "
                                                     + "capacity INTEGER NOT NULL CHECK(capacity > 0), "
                                                     + "reward_available INTEGER NOT NULL DEFAULT 0 "
                                                     + "CHECK(reward_available IN (0,1)));";

private static final String CREATE_DEPARTMENT_DOCTORS_TABLE = "CREATE TABLE IF NOT EXISTS department_doctors ("
                                                            + "department_name TEXT NOT NULL, "
                                                            + "doctor_national_code TEXT NOT NULL, "
                                                            + "PRIMARY KEY(department_name,doctor_national_code));";

private static final String CREATE_DEPARTMENT_PATIENTS_TABLE = "CREATE TABLE IF NOT EXISTS department_patients ("
                                                             + "department_name TEXT NOT NULL, "
                                                             + "patient_national_code TEXT NOT NULL, "
                                                             + "PRIMARY KEY(department_name,patient_national_code));";

private static final String CREATE_BILLS_TABLE = "CREATE TABLE IF NOT EXISTS bills ("
                                                + "bill_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                                                + "appointment_id INTEGER NOT NULL UNIQUE, "
                                                + "amount REAL NOT NULL CHECK(amount > 0), "
                                                + "paid INTEGER NOT NULL DEFAULT 0 "
                                                + "CHECK(paid IN (0,1)));";

private static final String CREATE_HOSPITAL_STATE_TABLE =
        "CREATE TABLE IF NOT EXISTS hospital_state ("
      + "state_id INTEGER PRIMARY KEY CHECK(state_id = 1), "
      + "budget REAL NOT NULL CHECK(budget >= 0), "
      + "capacity INTEGER NOT NULL CHECK(capacity > 0), "
      + "emergency_cost REAL NOT NULL CHECK(emergency_cost >= 0));";
}
