
package HospitalManagement.model;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import HospitalManagement.util.Logger;
import HospitalManagement.database.PatientDAO;
import HospitalManagement.database.DoctorDAO;
import HospitalManagement.database.DepartmentDAO;
import HospitalManagement.database.AppointmentDAO;
import HospitalManagement.database.BillDAO;
import HospitalManagement.database.HospitalStateDAO;
public class Hospital {
  private ArrayList<Doctor> doctors;
  private ArrayList<Patient> patients;
  private ArrayList<Department> departments;
  private ArrayList<Appointment> appointments;
  private ArrayList<Bill> bills;
  private double budget;
  private static final double baseAppointmentCost = 100000;
  private final double emergencyCost;
  private int capacity;
public Hospital(double budget, int capacity, double emergencyCost){
    if(budget < 0)
        throw new IllegalArgumentException("Budget cannot be negative");
    if(capacity <= 0)
        throw new IllegalArgumentException("capacity must be greater than zero");
    if(emergencyCost < 0)
        throw new IllegalArgumentException("emergency cost cannot be negative");
    doctors = new ArrayList<>();
    patients = new ArrayList<>();
    departments = new ArrayList<>();
    appointments = new ArrayList<>();
    bills = new ArrayList<>();
    this.budget = budget;
    this.capacity = capacity;
    this.emergencyCost = emergencyCost;
}
public boolean chargePatientBalance(String patientNationalCode,double amount){
    if(patientNationalCode == null || patientNationalCode.trim().isEmpty()){
        Logger.warning("Patient national code is null or empty");
        return false;
    }
    if(amount <= 0){
        Logger.warning("Patient charging amount must be positive");
        return false;
    }
    Patient patient = findPatientByNationalCode(patientNationalCode.trim());
    if(patient == null){
        Logger.warning("Patient not found");
        return false;
    }
    double oldBalance = patient.getBalance();
    patient.setBalance(oldBalance + amount);
    if(!PatientDAO.updatePatient(patient)){
        patient.setBalance(oldBalance);
        Logger.warning("Patient charging failed - database update failed");
        return false;
    }
    Logger.info("Patient balance charged successfully"
            + "\nNational code: " + patientNationalCode
            + "\nAmount: " + amount);
    return true;
}
private boolean isInvalidText(String value){
    return value == null || value.trim().isEmpty();
}
public int getCapacity(){
    return capacity;
}
private boolean createAppointmentAfterValidation(Doctor doctor,Patient patient,LocalDate date,LocalTime time,double bookingCost){
    double oldBalance = patient.getBalance();
    patient.setBalance(oldBalance - bookingCost);
    if(!PatientDAO.updatePatient(patient)){
        patient.setBalance(oldBalance);
        Logger.warning("Appointment creation failed - patient balance could not be saved");
        return false;
    }
    Appointment appointment = new Appointment(patient,doctor,date,time);
    appointment.setBookingCost(bookingCost);
    if(!AppointmentDAO.insertAppointment(appointment)){
        patient.setBalance(oldBalance);
        PatientDAO.updatePatient(patient);
        Logger.warning("Appointment creation failed - database insert failed");
        return false;
    }
    addBudget(bookingCost);
    addAppointment(appointment);
    return true;
}
private boolean validateCommonAppointmentConditions(Doctor doctor, Patient patient, LocalDate date, LocalTime time){
    int count = 0;
    if(patient == null){
        Logger.warning("Appointment validation failed - patient not found");
        return false;}
    if(doctor == null){
        Logger.warning("Appointment validation failed - doctor not found");
        return false;}
    if(date == null || time == null){
        Logger.warning("Appointment validation failed - date or time is null");
        return false;}
    if(date.isBefore(LocalDate.now())){
        Logger.warning("Appointment validation failed - appointment date is in the past");
        return false;}
    if(date.equals(LocalDate.now()) && time.isBefore(LocalTime.now())){
        Logger.warning("Appointment validation failed - appointment time is before now");
        return false;}
    if(time.isBefore(doctor.getShiftStart()) || !time.plusHours(1).isAfter(time) || time.plusHours(1).isAfter(doctor.getShiftEnd())){
        Logger.warning("Appointment validation failed - appointment time is outside of doctor's shift");
            return false;}
    for(Appointment appointment : appointments){
    if(appointment.getPatient()==patient && appointment.getDate().equals(date) && appointment.getTime().equals(time) && !appointment.isCancelled()){
        Logger.warning("Appointment validation failed - patient already has an appointment at this time");
        return false;}
    if(appointment.getDoctor()==doctor && appointment.getDate().equals(date) && !appointment.isCancelled())
        count++;}
    if(count>=doctor.getDailyAppointmentCapacity()){
        Logger.warning("Appointment validation failed - doctor's appointments capacity reached");
        return false;}
    return true;
}
public boolean isHospitalFull(){
    int admittedPatients = 0;
    for(Department department : departments){
        admittedPatients += department.getPatients().size();
    }
    return admittedPatients >= capacity;
}
public boolean addDoctor(Doctor doctor){
    if(doctor == null){
        Logger.warning("Doctor addition failed - doctor is null");
        return false;
    }
    if(findDoctorByNationalCode(doctor.getNationalCode()) != null){
        Logger.warning("Doctor addition failed - doctor already exists");
        return false;
    }
    if(!DoctorDAO.insertDoctor(doctor)){
        Logger.warning("Doctor addition failed - database insert failed");
        return false;
    }
    doctors.add(doctor);
    Logger.info("Doctor added successfully");
    return true;
}
private void removeDoctor(Doctor doctor){
    doctors.remove(doctor);
}
public boolean removeDoctorByNationalCode(String nationalCode){
    if(isInvalidText(nationalCode)){
        Logger.warning("Doctor removal failed - national code is null or empty");
        return false;}
    String cleanedCode = nationalCode.trim();
    Doctor doctor = findDoctorByNationalCode(cleanedCode);
    if(doctor == null){
        Logger.warning("Doctor removal failed - doctor not found");
        return false;}
    if(findDepartmentByDoctor(cleanedCode) != null){
        Logger.warning("Doctor removal failed - doctor is assigned to a department");
        return false;}
    for(Appointment appointment : appointments){
        if(appointment.getDoctor().equals(doctor)){
            Logger.warning("Doctor removal failed - doctor has appointment history");
            return false;}}
    if(!DoctorDAO.deleteDoctorByNationalCode(cleanedCode)){
    Logger.warning("Doctor removal failed - database deletion failed");
    return false;
    }
    removeDoctor(doctor);
    Logger.info("Doctor removed successfully");
    return true;
}
public boolean updateDoctorPhone(String nationalCode, String phoneNumber){
    if(isInvalidText(nationalCode) || isInvalidText(phoneNumber)){
        Logger.warning("Doctor phone update failed - invalid input");
        return false;}
    if(!phoneNumber.trim().matches("09\\d{9}")){ 
        Logger.warning("Doctor phone number must contain 11 digits and starts with 09");
        return false;}
    Doctor doctor = findDoctorByNationalCode(nationalCode);
    if(doctor == null){
        Logger.warning("Doctor phone update failed - doctor not found");
        return false;}
    doctor.setPhoneNumber(phoneNumber);
    Logger.info("Doctor phone updated successfully");
        return true;
}
public boolean updateDoctorAge(String nationalCode, int age){
    if(isInvalidText(nationalCode) || age <= 0 || age > 120){
        Logger.warning("Doctor age must be between 1 and 120");
        return false;}
    Doctor doctor = findDoctorByNationalCode(nationalCode);
    if(doctor == null){
        Logger.warning("Doctor age update failed - doctor not found");
        return false;}
    doctor.setAge(age);
    Logger.info("Doctor age updated successfully");
        return true;
}
public boolean updateDoctorFirstName(String nationalCode, String firstName){
    if(isInvalidText(nationalCode) || isInvalidText(firstName)){
        Logger.warning("Doctor first name update failed - invalid input");
        return false;}
    Doctor doctor = findDoctorByNationalCode(nationalCode);
    if(doctor == null){
        Logger.warning("Doctor first name update failed - doctor not found");
        return false;}
    doctor.setFirstName(firstName);
    Logger.info("Doctor first name updated successfully");
        return true;
}
public boolean updateDoctorLastName(String nationalCode, String lastName){
    if(isInvalidText(nationalCode) || isInvalidText(lastName)){
        Logger.warning("Doctor last name update failed - invalid input");
        return false;}
    Doctor doctor = findDoctorByNationalCode(nationalCode);
    if(doctor == null){
        Logger.warning("Doctor last name update failed - doctor not found");
        return false;}
    doctor.setLastName(lastName);
    Logger.info("Doctor last name updated successfully");
        return true;
}
public boolean updateDoctorSpecialization(String nationalCode, String specialization){
    if(isInvalidText(nationalCode) || isInvalidText(specialization)){
        Logger.warning("Doctor specialization update failed - invalid input");
        return false;}
    Doctor doctor = findDoctorByNationalCode(nationalCode);
    if(doctor == null){
        Logger.warning("Doctor specialization update failed - doctor not found");
        return false;}
    doctor.setSpecialization(specialization);
    Logger.info("Doctor specialization updated successfully");
        return true;
}
public boolean updateDoctorVisitPrice(String nationalCode, double visitPrice){
    if(isInvalidText(nationalCode) || visitPrice <= 0)
        return false;
    Doctor doctor = findDoctorByNationalCode(nationalCode);
    if(doctor == null){
        Logger.warning("Doctor visit price update failed - doctor not found");
        return false;}
    doctor.setVisitPrice(visitPrice);
    Logger.info("Doctor visit price updated successfully");
        return true;
}
public boolean saveDoctorChanges(Doctor doctor){
    if(doctor == null){
        Logger.warning("Doctor update failed - doctor is null");
        return false;
    }
    if(!doctors.contains(doctor)){
        Logger.warning("Doctor update failed - doctor does not belong to hospital");
        return false;
    }
    if(!DoctorDAO.updateDoctor(doctor)){
        Logger.warning("Doctor update failed - database update failed");
        return false;
    }
    Logger.info("Doctor changes saved successfully");
    return true;
}
public boolean addPatient(Patient patient){
    if(patient == null){
        Logger.warning("Patient addition failed - patient is null");
        return false;
    }
    if(findPatientByNationalCode(patient.getNationalCode()) != null){
        Logger.warning("Patient addition failed - patient already exists");
        return false;
    }
    if(!PatientDAO.insertPatient(patient)){
        Logger.warning("Patient addition failed - database insert failed");
        return false;
    }
    patients.add(patient);
    Logger.info("Patient added successfully");
    return true;
}
private void removePatient(Patient patient){
    patients.remove(patient);
}
public boolean removePatientByNationalCode(String nationalCode){
    if(isInvalidText(nationalCode)){
        Logger.warning("Patient removal failed - national code is null or empty");
        return false;}
    String cleanedCode = nationalCode.trim();
    Patient patient = findPatientByNationalCode(cleanedCode);
    if(patient == null){
        Logger.warning("Patient removal failed - patient not found");
        return false;}
    if(findDepartmentByPatient(cleanedCode) != null){
        Logger.warning("Patient removal failed - patient is currently admitted");
        return false;}
    for(Appointment appointment : appointments){
        if(appointment.getPatient().equals(patient)){
            Logger.warning("Patient removal failed - patient has appointment history");
            return false;}}
    if(!PatientDAO.deletePatientByNationalCode(cleanedCode)){
    Logger.warning("Patient removal failed - database deletion failed");
    return false;
    }
    removePatient(patient);
    Logger.info("Patient removed successfully");
    return true;
}
public boolean updatePatientPhone(String nationalCode, String phoneNumber){
    if(isInvalidText(nationalCode) || isInvalidText(phoneNumber)){
        Logger.warning("Patient phone update failed - invalid input");
        return false;}
    if(!phoneNumber.trim().matches("09\\d{9}")){ 
        Logger.warning("Patient phone number must contain 11 digits and starts with 09");
        return false;}
    Patient patient = findPatientByNationalCode(nationalCode);
    if(patient == null){
        Logger.warning("Patient phone update failed - patient not found");
        return false;}
    patient.setPhoneNumber(phoneNumber);
    Logger.info("Patient phone updated successfully");
        return true;
}
public boolean updatePatientAge(String nationalCode, int age){
    if(isInvalidText(nationalCode) || age <= 0 || age > 120){
        Logger.warning("Patient age must be between 1 and 120");
        return false;}
    Patient patient = findPatientByNationalCode(nationalCode);
    if(patient == null){
        Logger.warning("Patient age update failed - patient not found");
        return false;}
    patient.setAge(age);
    Logger.info("Patient age updated successfully");
        return true;
}
public boolean updatePatientFileNumber(String nationalCode, String fileNumber){
    if(isInvalidText(nationalCode) || isInvalidText(fileNumber)){
        Logger.warning("Patient file number update failed - invalid input");
        return false;}
    Patient patient = findPatientByNationalCode(nationalCode);
    if(patient == null){
        Logger.warning("Patient file number update failed - patient not found");
        return false;}
    patient.setFileNumber(fileNumber);
    Logger.info("Patient file number updated successfully");
        return true;
}
public boolean updatePatientFirstName(String nationalCode, String firstName){
    if(isInvalidText(nationalCode) || isInvalidText(firstName)){
        Logger.warning("Patient first name update failed - invalid input");
        return false;}
    Patient patient = findPatientByNationalCode(nationalCode);
    if(patient == null){
        Logger.warning("Patient first name update failed - patient not found");
        return false;}
    patient.setFirstName(firstName);
    Logger.info("Patient first name updated successfully");
        return true;
}
public boolean updatePatientLastName(String nationalCode, String lastName){
    if(isInvalidText(nationalCode) || isInvalidText(lastName)){
        Logger.warning("Patient last name update failed - invalid input");
        return false;}
    Patient patient = findPatientByNationalCode(nationalCode);
    if(patient == null){
        Logger.warning("Patient last name update failed - patient not found");
        return false;}
    patient.setLastName(lastName);
    Logger.info("Patient last name updated successfully");
        return true;
}
public boolean savePatientChanges(Patient patient){
    if(patient == null){
        Logger.warning("Patient update failed - patient is null");
        return false;
    }
    if(!patients.contains(patient)){
        Logger.warning("Patient update failed - patient does not belong to hospital");
        return false;
    }
    if(!PatientDAO.updatePatient(patient)){
        Logger.warning("Patient update failed - database update failed");
        return false;
    }
    Logger.info("Patient changes saved successfully");
    return true;
}
public boolean addDepartment(Department department){
    if(department == null){
        Logger.warning("Department addition failed - department is null");
        return false;}
    if(department.getName() == null || department.getName().trim().isEmpty()){
        Logger.warning("Department addition failed - department name is invalid");
        return false;
    }
    if(findDepartmentByName(department.getName()) != null){
        Logger.warning("Department addition failed - department already exists");
        return false;
    }
    if(!DepartmentDAO.insertDepartment(department)){
    Logger.warning("Department addition failed - database insert failed");
    return false;
    }
    departments.add(department);
    Logger.info("Department added successfully");
    return true;
}
private void removeDepartment(Department department){
    departments.remove(department);
}
public Department findDepartmentByName(String name){
    if(isInvalidText(name))
        return null;
    String cleanedName = name.trim();
    for(Department department : departments){
        if(department.getName().equals(cleanedName))
            return department;}
            return null;
}
public boolean removeDepartmentByName(String name){
    if(isInvalidText(name)){
        Logger.warning("Department removal failed - department name is null");
        return false;}
    String cleanedName = name.trim();
    Department department = findDepartmentByName(cleanedName);
    if(department == null){
        Logger.warning("Department removal failed - department not found");
        return false;}
    if(!department.getDoctors().isEmpty() || !department.getPatients().isEmpty()){
        Logger.warning("Department removal failed - department is not empty");
        return false;
    }
    if(!DepartmentDAO.deleteDepartmentByName(cleanedName)){
    Logger.warning("Department removal failed - database deletion failed");
    return false;
    }
        removeDepartment(department);
        Logger.info("Department removed successfully");
        return true;
}
private void addAppointment(Appointment appointment){
    appointments.add(appointment);
}
public ArrayList <Appointment> getWaitingAppointments(){
    ArrayList<Appointment> waitingAppointments = new ArrayList<>();
    for(Appointment appointment : appointments){
        if(appointment.isCompleted())
            continue;
        if(appointment.isCancelled())
            continue;
        waitingAppointments.add(appointment);
    }
    return waitingAppointments;
}
public boolean scheduleAppointment(String doctorNationalCode, String patientNationalCode, LocalDate date, LocalTime time){
    Patient patient = findPatientByNationalCode(patientNationalCode);
    Doctor doctor = findDoctorByNationalCode(doctorNationalCode);
    if(!validateCommonAppointmentConditions(doctor,patient,date,time))
        return false;
    for(Appointment appointment : appointments){
        if(appointment.getDoctor()==doctor && appointment.getDate().equals(date) && appointment.getTime().equals(time) && !appointment.isCancelled()){
            Logger.warning("Scheduling appointment failed - doctor already has an appointment at this time");
            return false;}}
        if(patient.getBalance()<baseAppointmentCost){
            Logger.warning("Scheduling appointment failed - patient's balance is not enough");
            return false;}
        boolean created = createAppointmentAfterValidation(doctor,patient,date,time,baseAppointmentCost);
        if(!created)
            return false;
        Logger.info("Scheduled appointment successfully");
            return true;
}
public boolean emergencyAppointment(String doctorNationalCode, String patientNationalCode, LocalDate date, LocalTime time){
    Patient patient = findPatientByNationalCode(patientNationalCode);
    Doctor doctor = findDoctorByNationalCode(doctorNationalCode);
    if(!validateCommonAppointmentConditions(doctor,patient,date,time))
        return false;
    if(!patient.isEmergency()){
        Logger.warning("Emergency appointment failed - patient is not emergency");
        return false;}
    if(patient.getBalance() < emergencyCost+baseAppointmentCost){
        Logger.warning("Emergency appointment failed - patient's balance is not enough");
        return false;}
    for(Appointment appointment : appointments){
        if(appointment.getDoctor().equals(doctor) && appointment.getTime().equals(time) && appointment.getDate().equals(date) && !appointment.isCancelled()){
            boolean shifted = shiftAppointment(doctor, date, time);
            if(!shifted)
                return false;
            break;}}
    boolean created = createAppointmentAfterValidation(doctor,patient,date,time,baseAppointmentCost + emergencyCost);
    if(!created)
        return false;
    Logger.info("Emergency appointment scheduled successfully");
    Logger.info("fee added to hospital budget successfully");
        return true;
}
private boolean patientHasAppointmentAt(Patient patient, LocalDate date, LocalTime time){
    if(patient == null || date == null || time == null)
        return false;
    for(Appointment appointment : appointments){
        if(appointment.getPatient().equals(patient) && appointment.getDate().equals(date) && appointment.getTime().equals(time) && !appointment.isCancelled()){
            return true;}}
        return false;
}
private boolean shiftAppointment(Doctor doctor, LocalDate date, LocalTime time){
    LocalTime nextTime = time.plusHours(1);
    for(Appointment appointment : appointments)
        if(appointment.getTime().equals(time) && appointment.getDate().equals(date) && appointment.getDoctor().equals(doctor) && !appointment.isCancelled()){
            if(nextTime.plusHours(1).isAfter(doctor.getShiftEnd()) || !nextTime.isAfter(time)){ //new appointment should not be in next day.
            Logger.warning("Shifting appointment failed - new appointment exceeds doctor's shift");
            return false;}
            if(patientHasAppointmentAt(appointment.getPatient(), date, nextTime)){
                Logger.warning("Shifting appointment failed - patient already has an appointment at the new time");
                return false;
            }
            boolean shifted = shiftAppointment(doctor, date, nextTime);
            if(!shifted){
                return false;}
            int appointmentId = AppointmentDAO.findAppointmentId(appointment);
            if(appointmentId <= 0 || !AppointmentDAO.updateAppointmentTime(appointmentId,nextTime)){
            Logger.warning("Shifting appointment failed - database update failed");
                return false;
            }
            appointment.setTime(nextTime);
            Logger.info("Appointment rescheduled due to emergency");
        }
    return true;
}   
public Appointment findAppointment(String doctorNationalCode, String patientNationalCode, LocalDate date, LocalTime time){
    if(doctorNationalCode == null || patientNationalCode == null || date == null || time  == null)
        return null;
    for(Appointment appointment : appointments){
        if(appointment.isCancelled()){
            continue;}
        if(appointment.getDoctor().getNationalCode().equals(doctorNationalCode) && appointment.getPatient().getNationalCode().equals(patientNationalCode) && appointment.getDate().equals(date) && appointment.getTime().equals(time))
            return appointment;}
        return null;
}
public boolean completeAppointment(Appointment appointment){
    if(appointment == null){
        Logger.warning("Appointment completion failed - appointment is null");
        return false;}
    if(!appointments.contains(appointment)){
        Logger.warning("Appointment completion failed - appointment is not in the list");
        return false;}
    if(appointment.isCompleted()){
        Logger.warning("Appointment completion failed - appointment is already completed");
        return false;}
    if(appointment.getDate().isAfter(LocalDate.now()) || appointment.getDate().equals(LocalDate.now()) && appointment.getTime().isAfter(LocalTime.now())){
        Logger.warning("Appointment completion failed - appointment time has not arrived");
        return false;}
    if(appointment.isCancelled()){
        Logger.warning("Appointment completion failed - appointment is already cancelled");
        return false;
    }
    int appointmentId = AppointmentDAO.findAppointmentId(appointment);
    if(appointmentId <= 0 || !AppointmentDAO.completeAppointment(appointmentId)){
    Logger.warning("Appointment completion failed - database update failed");
        return false;
    }
    appointment.setCompleted(true);
    Logger.info("Appointment completed successfully");
        return true;
}
private void subtractBudget(double amount){
    budget -= amount;
    saveHospitalState();
}
public boolean cancelAppointment(Appointment appointment){
    if(appointment == null){
        Logger.warning("Appointment cancellation failed - appointment is null");
        return false;}
    if(!appointments.contains(appointment)){
        Logger.warning("Appointment cancellation failed - appointment is not in the list");
        return false;}
    if(appointment.isCancelled()){
        Logger.warning("Appointment cancellation failed - appointment is already cancelled");
        return false;}
    if(appointment.isCompleted()){
        Logger.warning("Appointment cancellation failed - appointment is already completed");
        return false;}
    if(appointment.getDate().isBefore(LocalDate.now()) || appointment.getDate().equals(LocalDate.now()) && appointment.getTime().isBefore(LocalTime.now())){
        Logger.warning("Appointment cancellation failed - appointment date or time is expired");
        return false;}
    int appointmentId = AppointmentDAO.findAppointmentId(appointment);
    if(appointmentId <= 0){
        Logger.warning("Appointment cancellation failed - database appointment not found");
    return false;
    }
    double oldBalance = appointment.getPatient().getBalance();
    appointment.getPatient().setBalance(oldBalance + appointment.getBookingCost());
    if(!PatientDAO.updatePatient(appointment.getPatient())){
        appointment.getPatient().setBalance(oldBalance);
    Logger.warning("Appointment cancellation failed - patient balance could not be saved");
    return false;
}
if(!AppointmentDAO.cancelAppointment(appointmentId)){
    appointment.getPatient().setBalance(oldBalance);
    PatientDAO.updatePatient(appointment.getPatient());
    Logger.warning("Appointment cancellation failed - database update failed");
    return false;
}
    appointment.setCancelled(true);
    subtractBudget(appointment.getBookingCost());
    Logger.info("Appointment cancelled successfully");
    return true;
}
private void addBill(Bill bill){
    bills.add(bill);
}
public boolean createBill(Appointment appointment){
    if(appointment == null){
        Logger.warning("Bill creation failed - appointment is null");
        return false;}
    if(!(appointments.contains(appointment))){
        Logger.warning("Bill creation failed - appointment not found");
        return false;}
    if(appointment.isCancelled()){
        Logger.warning("Bill creation failed - appointment is cancelled");
        return false;}
    if(!appointment.isCompleted()){
        Logger.warning("Bill creation failed - appointment is not completed");
        return false;}
    for(Bill bill : bills)
        if(bill.getAppointment() == appointment){
            Logger.warning("Bill creation failed - bill already exists");
            return false;}
    Bill bill = new Bill(appointment);
    if(!BillDAO.insertBill(bill)){
    Logger.warning(
            "Bill creation failed - database insert failed");
    return false;
    }
        addBill(bill);
        Logger.info("Bill created successfully - amount: " + bill.getAmount());
        return true;
}
public Bill findBill(Appointment appointment){
    if(appointment == null)
        return null;
    for(Bill bill : bills)
        if(bill.getAppointment() == appointment)
            return bill;
        return null;
}
public boolean payBill(Appointment appointment){
    if(appointment == null){
        Logger.warning("Bill payment failed - appointment is null");
        return false;}
    Bill bill = findBill(appointment);
    if(bill == null){
        Logger.warning("Bill payment failed - bill not found");
        return false;}
    if(bill.isPaid()){
        Logger.warning("Bill payment failed - bill is already paid");
        return false;}
    if(appointment.getPatient().getBalance()<bill.getAmount()){
        Logger.warning("Bill payment failed - patient's balance is not enough");
        return false;}
    Patient patient = appointment.getPatient();
    double oldBalance = patient.getBalance();
    patient.setBalance(oldBalance - bill.getAmount());
    if(!PatientDAO.updatePatient(patient)){
    patient.setBalance(oldBalance);
    Logger.warning("Bill payment failed - patient balance database update failed");
    return false;
    }
    int appointmentId = AppointmentDAO.findAppointmentId(appointment);
    if(appointmentId <= 0 || !BillDAO.markBillAsPaid(appointmentId)){
    patient.setBalance(oldBalance);
    PatientDAO.updatePatient(patient);
    Logger.warning("Bill payment failed - bill database update failed");
    return false;
    }
    addBudget(bill.getAmount());
    bill.setPaid(true);
    Logger.info("Bill paid successfully - amount: " + bill.getAmount());
    return true;
}
public ArrayList<Doctor> getDoctors() {
    return new ArrayList<>(doctors);
}
public ArrayList<Patient> getPatients() {
    return new ArrayList<>(patients);
}
public ArrayList<Department> getDepartments() {
    return new ArrayList<>(departments);
}
public ArrayList<Appointment> getAppointments() {
    return new ArrayList<>(appointments);
}
public ArrayList<Bill> getBills() {
    return new ArrayList<>(bills);
}
public double getBudget(){
    return budget;
}
private void addBudget(double amount){
    budget +=amount;
    saveHospitalState();
}
public boolean checkDepartmentReward(Department department){
    if(department == null){
        Logger.warning("Department reward check failed - department is null");
        return false;}
    if(!departments.contains(department)){
        Logger.warning("Department reward check failed - department does not belong to hospital");
        return false;}
    if(!department.getPatients().isEmpty())
        return false;
    if(department.isRewardAvailable()){
        addBudget(500000);
        department.setRewardAvailable(false);
        Logger.info("Department reward added successfully - amount: 500000");
        return true;}
    return false;
}
public boolean dischargePatient(String patientNationalCode){
    if(isInvalidText(patientNationalCode)){
        Logger.warning("Patient discharge failed - national code is null or empty");
        return false;}
    String cleanedCode = patientNationalCode.trim();
    Patient patient = findPatientByNationalCode(cleanedCode);
    if(patient == null){
        Logger.warning("Patient discharge failed - patient not found");
        return false;}
    Department department = findDepartmentByPatient(cleanedCode);
    if(department == null){
        Logger.warning("Patient discharge failed - department not found");
        return false;}
    for(Bill bill : bills){
        if(bill.getPatient().equals(patient) && !bill.isPaid()){
            Logger.warning("Patient discharge failed - patient has unpaid bill");
            return false;
        }
    }
    if(!DepartmentDAO.removePatientFromDepartment(department.getName(),cleanedCode)){
    Logger.warning("Patient discharge failed - database update failed");
    return false;
    }
        boolean removed = department.removePatientByNationalCode(cleanedCode);
    if(!removed)
        return false;
    checkDepartmentReward(department);
    DepartmentDAO.updateDepartment(department);
    Logger.info("Patient discharged successfully");
        return true;
}
public boolean removeDoctorFromDepartment(String doctorNationalCode){
    if(isInvalidText(doctorNationalCode)){
        Logger.warning("Doctor removal from department failed - national code is invalid");
        return false;
    }
    Department department = findDepartmentByDoctor(doctorNationalCode);
    if(department == null){
        Logger.warning("Doctor removal from department failed - doctor is not assigned to a department");
        return false;
    }
    if(!DepartmentDAO.removeDoctorFromDepartment(
        department.getName(),
        doctorNationalCode)){
    Logger.warning("Doctor removal from department failed - database update failed");
    return false;
    }
    boolean removed = department.removeDoctorByNationalCode(doctorNationalCode);
    if(!removed)
        return false;
    Logger.info("Doctor removed from department successfully");
        return true;
}
public Patient findPatientByNationalCode(String nationalCode){
    if(isInvalidText(nationalCode)){
        return null;
    }
    String cleanedCode = nationalCode.trim();
    for(Patient patient : patients){
        if(patient.getNationalCode().equals(cleanedCode))
            return patient;
    }
            return null;
}
public Doctor findDoctorByNationalCode(String nationalCode){
    if(isInvalidText(nationalCode)){
        return null;
    }
    String cleanedCode = nationalCode.trim();
    for(Doctor doctor : doctors){
        if(doctor.getNationalCode().equals(cleanedCode))
            return doctor;
    }
            return null;
}
public boolean assignDoctorToDepartment(String nationalCode , String name){
    Doctor doctor = findDoctorByNationalCode(nationalCode);
    Department department = findDepartmentByName(name);
    if(doctor == null){
        Logger.warning("Doctor assignment failed - doctor not found");
        return false;}
    if(department == null){
        Logger.warning("Doctor assignment failed - department not found");
        return false;}
    if(findDepartmentByDoctor(nationalCode) != null){
        Logger.warning("Doctor assignment failed - doctor is already assigned to a department");
        return false;}
    boolean added = department.addDoctor(doctor);
    if(!added)
        return false;
    if(!DepartmentDAO.assignDoctorToDepartment(department.getName(),doctor.getNationalCode())){
    department.removeDoctorByNationalCode(doctor.getNationalCode());
    Logger.warning("Doctor assignment failed - database insert failed");
    return false;
    }
    return true;
}
public boolean assignPatientToDepartment(String nationalCode , String name){
    Patient patient = findPatientByNationalCode(nationalCode);
    Department department = findDepartmentByName(name);
    if(patient == null){
        Logger.warning("Patient assignment failed - patient not found");
        return false;}
    if(department == null){
        Logger.warning("Patient assignment failed - department not found");
        return false;}
    if(findDepartmentByPatient(nationalCode) != null){
        Logger.warning("Patient assignment failed - patient is already assigned to a department");
        return false;}
    if(isHospitalFull() && !patient.isEmergency()){
        Logger.warning("Patient assignment failed - Hospital capacity reached");
        return false;}
    boolean added = department.addPatient(patient);
    if(!added)
        return false;
    if(!DepartmentDAO.assignPatientToDepartment(department.getName(),patient.getNationalCode())){
    department.removePatientByNationalCode(patient.getNationalCode());
    Logger.warning("Patient assignment failed - database insert failed");
    return false;
    }
    DepartmentDAO.updateDepartment(department);
    return true;
}
public Department findDepartmentByPatient(String patientNationalCode){
    if(isInvalidText(patientNationalCode))
        return null;
    String cleanedCode = patientNationalCode.trim();
    for(Department department : departments)
        if(department.findPatientByNationalCode(cleanedCode) != null)
            return department;
    return null;
}
public Department findDepartmentByDoctor(String doctorNationalCode){
    if(isInvalidText(doctorNationalCode))
        return null;
    String cleanedCode = doctorNationalCode.trim();
    for(Department department : departments)
        if(department.findDoctorByNationalCode(cleanedCode) != null)
            return department;
    return null;
}
public String showDoctors(){
    String result = "";
    for(Doctor doctor : doctors){
        result += doctor.showInfo() + "\n";}
    return result;
}
public String showPatients(){
    String result = "";
    for(Patient patient : patients){
        result += patient.showInfo() + "\n";}
    return result;
}
public String showDepartments(){
    String result = "";
    for(Department department : departments){
        result += department.showInfo() + "\n";}
    return result;
}
public String showAppointments(){
    String result = "";
    for(Appointment appointment : appointments){
        result += appointment.showInfo() + "\n";}
    return result;
}
public String showBills(){
    String result = "";
    for(Bill bill : bills){
        result += bill.showInfo() + "\n";}
    return result;
}
public String showHospitalInfo(){
    return "Hospital Information\n"
            + "Doctors: " + doctors.size()
            + "\nPatients: " + patients.size()
            + "\nDepartments: " + departments.size()
            + "\nAppointments: " + appointments.size()
            + "\nBills: " + bills.size()
            + "\nBudget: " + "[" + budget + "]";
}
public static Hospital restoreFromDatabase(
        double budget, int capacity, double emergencyCost,
        ArrayList<Patient> patients,
        ArrayList<Doctor> doctors,
        ArrayList<Department> departments,
        ArrayList<Appointment> appointments,
        ArrayList<Bill> bills){
    Hospital hospital = new Hospital(budget,capacity,emergencyCost);
    if(patients != null)
        hospital.patients.addAll(patients);
    if(doctors != null)
        hospital.doctors.addAll(doctors);
    if(departments != null)
        hospital.departments.addAll(departments);
    if(appointments != null)
        hospital.appointments.addAll(appointments);
    if(bills != null)
        hospital.bills.addAll(bills);
    return hospital;
}
private void saveHospitalState(){
    HospitalStateDAO.saveState(budget,capacity,emergencyCost);
}
}

