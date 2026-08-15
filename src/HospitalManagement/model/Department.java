
package HospitalManagement.model;
import HospitalManagement.util.Logger;
import java.util.ArrayList;
public class Department {
  private String name;
  private ArrayList <Doctor> doctors;
  private ArrayList <Patient> patients;
  private int capacity;
  private boolean rewardAvailable;
public Department(String name , int capacity){
    if(name == null || name.trim().isEmpty())
        throw new IllegalArgumentException("name is null or empty");
    if(capacity <= 0)
        throw new IllegalArgumentException("capacity must be positive");
  this.name = name.trim();
  this.capacity = capacity;
  doctors = new ArrayList<>();
  patients = new ArrayList<>();
  rewardAvailable = false;
}
public int getCapacity(){
    return capacity;
}
public String getName(){
    return name;
}
void setName(String name){
    if(name == null || name.trim().isEmpty())
        throw new IllegalArgumentException("name is null or empty");
    this.name = name.trim();
}
public boolean isRewardAvailable(){
    return rewardAvailable;
}
void setRewardAvailable(boolean rewardAvailable){
    this.rewardAvailable = rewardAvailable;
}
public Doctor findDoctorByNationalCode(String nationalCode){
        if(nationalCode == null){
        return null;
    }
    for(Doctor doctor : doctors){
        if(doctor.getNationalCode().equals(nationalCode))
            return doctor;
    }
            return null;
}
public boolean addDoctor(Doctor doctor){
        if(doctor == null){
            Logger.warning("Doctor addition to department failed - doctor is null");
            return false;}
        if(findDoctorByNationalCode(doctor.getNationalCode()) == null){
            doctors.add(doctor);
            Logger.info("Doctor added to department successfully");
                return true;}
            Logger.warning("Doctor addition to department failed - doctor already exists");
                return false;
}
public boolean removeDoctorByNationalCode(String nationalCode){
    if(nationalCode == null){
        Logger.warning("Removing doctor failed - national code is null");
        return false;}
    Doctor doctor = findDoctorByNationalCode(nationalCode);
    if(doctor == null){
        Logger.warning("Removing doctor failed - doctor not found");
        return false;}
    removeDoctor(doctor);
        Logger.info("Doctor removed successfully");
        return true;
}
private void removeDoctor(Doctor doctor){
    doctors.remove(doctor);
}
public Patient findPatientByNationalCode(String nationalCode){
    if(nationalCode == null){
        return null;
    }
    for(Patient patient : patients){
        if(patient.getNationalCode().equals(nationalCode))
            return patient;
    }
            return null;
}
public boolean addPatient(Patient patient){
        if(patient == null){
            Logger.warning("Patient addition failed - patient is null");
            return false;}
        if(patients.size()>=capacity){
            Logger.warning("Patient addition failed - department capacity reached");
            return false;}
        if(findPatientByNationalCode(patient.getNationalCode()) == null){
            patients.add(patient);
            Logger.info("Patient added successfully");
            rewardAvailable = true;
                return true;}
        Logger.warning("Patient addition failed - patient already exists");
            return false;
}
public boolean removePatientByNationalCode(String nationalCode){
    if(nationalCode == null){
        Logger.warning("Patient removal failed - national code is null");
        return false;}
    Patient patient = findPatientByNationalCode(nationalCode);
    if(patient == null){
        Logger.warning("Patient removal failed - patient not found");
        return false;}
    removePatient(patient);
    Logger.info("Patient removed successfully");
    return true;
}
private void removePatient(Patient patient){
    patients.remove(patient);
}
public ArrayList<Doctor> getDoctors() {
    return new ArrayList <> (doctors);
}
public ArrayList<Patient> getPatients() {
    return new ArrayList <> (patients);
}
public static Department restoreFromDatabase(String name,int capacity,boolean rewardAvailable){
    Department department = new Department(name,capacity);
    department.rewardAvailable = rewardAvailable;
    return department;
}
public void restoreMembersFromDatabase(ArrayList<Doctor> restoredDoctors,ArrayList<Patient> restoredPatients){
    doctors.clear();
    patients.clear();
    if(restoredDoctors != null){
        doctors.addAll(restoredDoctors);
    }
    if(restoredPatients != null){
        if(restoredPatients.size() > capacity)
            throw new IllegalArgumentException("Restored patients exceed department capacity");
        patients.addAll(restoredPatients);
    }
}
public void updateDepartmentInfo(String name,int capacity){
    setName(name);
    if(capacity <= 0)
        throw new IllegalArgumentException("capacity must be positive");
    if(capacity < patients.size())
        throw new IllegalArgumentException("capacity cannot be less than current patient count");
    this.capacity = capacity;
}
public String showInfo(){
    return "Department Information\nName: " + name + "\nDoctors: " + doctors.size() + "\nPatients: " + patients.size() + "\nCapacity: " + capacity;
}
}