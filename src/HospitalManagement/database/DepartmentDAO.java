
package HospitalManagement.database;
import HospitalManagement.model.Department;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class DepartmentDAO{
    private static final String INSERT_DEPARTMENT = "INSERT INTO departments ("
                                                  + "name, capacity, reward_available"
                                                  + ") VALUES (?, ?, ?);";

private DepartmentDAO(){
}
public static boolean insertDepartment(Department department){
    if(department == null){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(INSERT_DEPARTMENT)){
        preparedStatement.setString(1,department.getName());
        preparedStatement.setInt(2,department.getCapacity());
        preparedStatement.setInt(3,department.isRewardAvailable() ? 1 : 0);
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Department could not be inserted: " + exception.getMessage());
        return false;
    }
}
private static final String SELECT_DEPARTMENT_BY_NAME = "SELECT name, capacity, reward_available "
                                                       + "FROM departments WHERE name = ?;";

public static Department findDepartmentByName(String name){
    if(name == null || name.trim().isEmpty()){
        return null;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_DEPARTMENT_BY_NAME)){
        preparedStatement.setString(1,name.trim());
        try(ResultSet resultSet = preparedStatement.executeQuery()){
            if(resultSet.next()){
                boolean rewardAvailable = resultSet.getInt("reward_available") == 1;
                return Department.restoreFromDatabase(
                resultSet.getString("name"),
                resultSet.getInt("capacity"),
                rewardAvailable
                );
            }
        }
    }
    catch(SQLException exception){
        System.out.println("Department could not be read: " + exception.getMessage());
    }
    return null;
}
private static final String SELECT_ALL_DEPARTMENTS = "SELECT name, capacity, reward_available "
                                                    + "FROM departments ORDER BY name;";

public static List<Department> findAllDepartments(){
    List<Department> departments = new ArrayList<>();
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_DEPARTMENTS);
        ResultSet resultSet = preparedStatement.executeQuery()){
        while(resultSet.next()){
            boolean rewardAvailable = resultSet.getInt("reward_available") == 1;
            Department department = Department.restoreFromDatabase(
                    resultSet.getString("name"),
                    resultSet.getInt("capacity"),
                    rewardAvailable
            );
            departments.add(department);
        }
    }
    catch(SQLException exception){
        System.out.println("Departments could not be read: " + exception.getMessage());
    }
    return departments;
}
private static final String UPDATE_DEPARTMENT = "UPDATE departments SET capacity = ?, "
                                               + "reward_available = ? WHERE name = ?;";

public static boolean updateDepartment(Department department){
    if(department == null){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_DEPARTMENT)){
        preparedStatement.setInt(1,department.getCapacity());
        preparedStatement.setInt(2,department.isRewardAvailable() ? 1 : 0);
        preparedStatement.setString(3,department.getName());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Department could not be updated: " + exception.getMessage());
        return false;
    }
}
private static final String DELETE_DEPARTMENT = "DELETE FROM departments WHERE name = ?;";

public static boolean deleteDepartmentByName(String name){
    if(name == null || name.trim().isEmpty()){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(DELETE_DEPARTMENT)){
        preparedStatement.setString(1,name.trim());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Department could not be deleted: " + exception.getMessage());
        return false;
    }
}
private static final String ASSIGN_DOCTOR_TO_DEPARTMENT =
        "INSERT INTO department_doctors "
      + "(department_name, doctor_national_code) "
      + "VALUES (?, ?);";

public static boolean assignDoctorToDepartment(String departmentName,String doctorNationalCode){
    if(departmentName == null || departmentName.trim().isEmpty()
            || doctorNationalCode == null
            || doctorNationalCode.trim().isEmpty()){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement =
                connection.prepareStatement(ASSIGN_DOCTOR_TO_DEPARTMENT)){
        preparedStatement.setString(1, departmentName.trim());
        preparedStatement.setString(2, doctorNationalCode.trim());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Doctor could not be assigned: " + exception.getMessage());
        return false;
    }
}
private static final String REMOVE_DOCTOR_FROM_DEPARTMENT =
        "DELETE FROM department_doctors "
      + "WHERE department_name = ? "
      + "AND doctor_national_code = ?;";

public static boolean removeDoctorFromDepartment(String departmentName,String doctorNationalCode){
    if(departmentName == null || departmentName.trim().isEmpty()
            || doctorNationalCode == null
            || doctorNationalCode.trim().isEmpty()){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement =
                connection.prepareStatement(REMOVE_DOCTOR_FROM_DEPARTMENT)){
        preparedStatement.setString(1, departmentName.trim());
        preparedStatement.setString(2, doctorNationalCode.trim());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Doctor could not be removed: " + exception.getMessage());
        return false;
    }
}
private static final String ASSIGN_PATIENT_TO_DEPARTMENT =
        "INSERT INTO department_patients "
      + "(department_name, patient_national_code) "
      + "VALUES (?, ?);";

public static boolean assignPatientToDepartment(String departmentName,String patientNationalCode){
    if(departmentName == null || departmentName.trim().isEmpty()
            || patientNationalCode == null
            || patientNationalCode.trim().isEmpty()){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement =
                connection.prepareStatement(ASSIGN_PATIENT_TO_DEPARTMENT)){
        preparedStatement.setString(1, departmentName.trim());
        preparedStatement.setString(2, patientNationalCode.trim());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Patient could not be assigned: " + exception.getMessage());
        return false;
    }
}
private static final String REMOVE_PATIENT_FROM_DEPARTMENT =
        "DELETE FROM department_patients "
      + "WHERE department_name = ? "
      + "AND patient_national_code = ?;";

public static boolean removePatientFromDepartment(String departmentName,String patientNationalCode){
    if(departmentName == null || departmentName.trim().isEmpty()
            || patientNationalCode == null
            || patientNationalCode.trim().isEmpty()){
        return false;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement =
                connection.prepareStatement(REMOVE_PATIENT_FROM_DEPARTMENT)){
        preparedStatement.setString(1, departmentName.trim());
        preparedStatement.setString(2, patientNationalCode.trim());
        int affectedRows = preparedStatement.executeUpdate();
        return affectedRows == 1;
    }
    catch(SQLException exception){
        System.out.println("Patient could not be removed: " + exception.getMessage());
        return false;
    }
}
private static final String SELECT_DOCTOR_CODES_BY_DEPARTMENT =
        "SELECT doctor_national_code "
      + "FROM department_doctors "
      + "WHERE department_name = ?;";

public static List<String> findDoctorNationalCodesByDepartment(String departmentName){
    List<String> doctorCodes = new ArrayList<>();
    if(departmentName == null || departmentName.trim().isEmpty()){
        return doctorCodes;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_DOCTOR_CODES_BY_DEPARTMENT)){
        preparedStatement.setString(1,departmentName.trim());
        try(ResultSet resultSet = preparedStatement.executeQuery()){
            while(resultSet.next()){
                doctorCodes.add(resultSet.getString("doctor_national_code"));
            }
        }
    } catch(SQLException exception){
        System.out.println("Doctor codes could not be read: " + exception.getMessage());
    }
    return doctorCodes;
}
private static final String SELECT_PATIENT_CODES_BY_DEPARTMENT =
        "SELECT patient_national_code "
      + "FROM department_patients "
      + "WHERE department_name = ?;";

public static List<String> findPatientNationalCodesByDepartment(String departmentName){
    List<String> patientCodes = new ArrayList<>();
    if(departmentName == null || departmentName.trim().isEmpty()){
        return patientCodes;
    }
    try(Connection connection = DatabaseConnection.connect();
        PreparedStatement preparedStatement = connection.prepareStatement(SELECT_PATIENT_CODES_BY_DEPARTMENT)){
        preparedStatement.setString(1,departmentName.trim());
        try(ResultSet resultSet = preparedStatement.executeQuery()){
            while(resultSet.next()){
                patientCodes.add(resultSet.getString("patient_national_code"));
            }
        }
    } catch(SQLException exception){
        System.out.println("Patient codes could not be read: " + exception.getMessage());
    }
    return patientCodes;
}
}