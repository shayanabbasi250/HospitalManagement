
package HospitalManagement.database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import HospitalManagement.model.Patient;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class PatientDAO {
    private static final String INSERT_PATIENT = "INSERT INTO patients ("
                                                + "national_code, first_name, "
                                                + "last_name, age, phone_number, "
                                                + " file_number, balance, emergency"
                                                + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?);";
private PatientDAO(){
}
public static boolean insertPatient(Patient patient){
    if(patient == null){
        return false;}
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(INSERT_PATIENT)){
            preparedStatement.setString(1, patient.getNationalCode());
            preparedStatement.setString(2, patient.getFirstName());
            preparedStatement.setString(3, patient.getLastName());
            preparedStatement.setInt(4, patient.getAge());
            preparedStatement.setString(5, patient.getPhoneNumber());
            preparedStatement.setString(6, patient.getFileNumber());
            preparedStatement.setDouble(7, patient.getBalance());
            preparedStatement.setInt(8, patient.isEmergency() ? 1 : 0);
            int affectedRows = preparedStatement.executeUpdate();
            return affectedRows == 1;
        }
    catch(SQLException exception){
        System.out.println("Patient could not be inserted: " + exception.getMessage());
            return false;
    }
}
    private static final String SELECT_PATIENT_BY_NATIONAL_CODE = "SELECT national_code, "
                                                                 + "first_name, last_name, age, "
                                                                 + "phone_number, file_number, balance, "
                                                                 + "emergency FROM patients WHERE national_code = ?;";
public static Patient findPatientByNationalCode(String nationalCode){
    if(nationalCode == null || nationalCode.trim().isEmpty()){
        return null;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_PATIENT_BY_NATIONAL_CODE)){
        preparedStatement.setString(1, nationalCode.trim());
        try(ResultSet resultSet = preparedStatement.executeQuery()){
            if(resultSet.next()){
                boolean emergency = resultSet.getInt("emergency") == 1;
                return Patient.restoreFromDatabase(resultSet.getString("first_name"), resultSet.getString("last_name"), resultSet.getString("national_code"), resultSet.getInt("age"), resultSet.getString("phone_number"), resultSet.getString("file_number"),emergency, resultSet.getDouble("balance"));
            }
        }
    } catch(SQLException exception){
        System.out.println("Patient could not be read: " + exception.getMessage());
    }
    return null;
}
    private static final String SELECT_ALL_PATIENTS = "SELECT national_code, first_name, "
                                                     + "last_name, age, phone_number, file_number, "
                                                     + "balance, emergency FROM patients ORDER BY last_name, "
                                                     + "first_name;";
public static List<Patient> findAllPatients(){
    List<Patient> patients = new ArrayList<>();
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_PATIENTS);
        ResultSet resultSet = preparedStatement.executeQuery()){
        while(resultSet.next()){
            boolean emergency = resultSet.getInt("emergency") == 1;
            Patient patient = Patient.restoreFromDatabase(resultSet.getString("first_name"), resultSet.getString("last_name"), resultSet.getString("national_code"), resultSet.getInt("age"), resultSet.getString("phone_number"), resultSet.getString("file_number"),emergency, resultSet.getDouble("balance"));
            patients.add(patient);}
        } catch(SQLException exception){
            System.out.println("Patients could not be read" + exception.getMessage());
    }
    return patients;
}
    private static final String UPDATE_PATIENT = "UPDATE patients SET first_name = ?, "
                                                + "last_name = ?, age = ?, phone_number = ?, "
                                                + "file_number = ?, balance = ?, emergency = ? "
                                                + "WHERE national_code = ?;";
public static boolean updatePatient(Patient patient){
    if(patient == null){
        return false;}
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_PATIENT)){
        preparedStatement.setString(1, patient.getFirstName());
        preparedStatement.setString(2, patient.getLastName());
        preparedStatement.setInt(3, patient.getAge());
        preparedStatement.setString(4, patient.getPhoneNumber());
        preparedStatement.setString(5, patient.getFileNumber());
        preparedStatement.setDouble(6, patient.getBalance());
        preparedStatement.setInt(7, patient.isEmergency() ? 1 : 0);
        preparedStatement.setString(8, patient.getNationalCode());
        int affectedRows = preparedStatement.executeUpdate();
            return affectedRows == 1;
        } catch(SQLException exception){
                System.out.println("Patient could not be updated: " + exception.getMessage());
                return false;}
}
    private static final String DELETE_PATIENT = "DELETE FROM patients WHERE national_code = ?;";
public static boolean deletePatientByNationalCode(String nationalCode){
    if(nationalCode == null || nationalCode.trim().isEmpty()){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(DELETE_PATIENT)){
        preparedStatement.setString(1, nationalCode.trim());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    } catch(SQLException exception){
        System.out.println("Patient could not be deleted: " + exception.getMessage());
        return false;
    }
}
private static final String SELECT_MAX_FILE_NUMBER =
        "SELECT MAX(CAST(SUBSTR(file_number,2) AS INTEGER)) AS max_number "
      + "FROM patients;";

public static String generateNextFileNumber(){
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_MAX_FILE_NUMBER);
        ResultSet resultSet = preparedStatement.executeQuery()){
        int nextNumber = 1;
        if(resultSet.next()){
            int maxNumber = resultSet.getInt("max_number");
            nextNumber = maxNumber + 1;
        }
        return String.format("P%04d",nextNumber);
    } catch(SQLException exception){
        System.out.println("Next file number could not be generated: " + exception.getMessage());
        return null;
    }
}
}
