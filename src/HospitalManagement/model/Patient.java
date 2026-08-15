
package HospitalManagement.model;
import HospitalManagement.util.Logger;
public class Patient extends Person{
  private String fileNumber;
  private MedicalRecord medicalRecord;
  private double balance;
  private boolean emergency;
public Patient(String firstName, String lastName, String nationalCode, int age, String phoneNumber, String fileNumber, boolean emergency){
  super(firstName,lastName,nationalCode,age,phoneNumber);
    if(fileNumber == null || fileNumber.trim().isEmpty())
        throw new IllegalArgumentException("File number is null or empty");
  this.fileNumber = fileNumber.trim(); 
  this.emergency = emergency;
  balance = 0;
  medicalRecord = null;
}
public static Patient restoreFromDatabase(String firstName, String lastName, String nationalCode, int age, String phoneNumber, String fileNumber, boolean emergency, double balance){
    Patient patient = new Patient(firstName,lastName,nationalCode,age,phoneNumber,fileNumber,emergency);
    patient.setBalance(balance);
    return patient;
}
public boolean isEmergency(){
    return emergency;
}
void setEmergency(boolean emergency){
    this.emergency = emergency;
}
public String getFileNumber(){
    return fileNumber;
}
void setFileNumber(String fileNumber){
    if(fileNumber == null || fileNumber.trim().isEmpty())
        throw new IllegalArgumentException("File number is null or empty");
    this.fileNumber = fileNumber.trim();
}
public MedicalRecord getMedicalRecord(){
    return medicalRecord;
}
public double getBalance(){
    return balance;
}
void setBalance(double balance){
    if(balance < 0)
        throw new IllegalArgumentException("Balance cannot be negative");
    this.balance = balance;
}
public boolean hasMedicalRecord(){
    return medicalRecord != null;
}
public boolean addMedicalRecord(MedicalRecord record){
    if(record == null){
        Logger.warning("Medical record addition failed - record is null");
        return false;}
    if(getMedicalRecord() != null){
        Logger.warning("Medical record addition failed - patient already has a medical record");
        return false;}
    medicalRecord = record;
    Logger.info("Medical record added successfully");
    return true;
}
@Override
public String toString(){
    return getFirstName() + " " + getLastName() + " - " + getNationalCode();
}
@Override
public String showInfo(){
    return "Patient Information\n" + super.showInfo() + "\nFileNumber: " + fileNumber + "\nEmergency: " + emergency + "\nBalance: " + balance + "\nMedical record: " + (hasMedicalRecord() ? "Yes" : "No");
}
public void updatePersonalInfo(String firstName, String lastName, int age, String phoneNumber,boolean emergency){
    setFirstName(firstName);
    setLastName(lastName);
    setAge(age);
    setPhoneNumber(phoneNumber);
    setEmergency(emergency);
}
}
