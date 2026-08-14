
package HospitalManagement.database;
import HospitalManagement.model.Appointment;
import HospitalManagement.model.Bill;
import HospitalManagement.model.Department;
import HospitalManagement.model.Doctor;
import HospitalManagement.model.Hospital;
import HospitalManagement.model.Patient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class HospitalLoader{
    
private HospitalLoader(){
}
public static Hospital loadHospital(double initialBudget, int initialCapacity, double initialEmergencyCost){
    HospitalStateRecord state = HospitalStateDAO.loadState();
    double budget;
    int capacity;
    double emergencyCost;
    if(state == null){
        budget = initialBudget;
        capacity = initialCapacity;
        emergencyCost = initialEmergencyCost;
        HospitalStateDAO.saveState(budget, capacity, emergencyCost);
    }
    else{
        budget = state.getBudget();
        capacity = state.getCapacity();
        emergencyCost = state.getEmergencyCost();
    }
    ArrayList<Patient> patients = new ArrayList<>(PatientDAO.findAllPatients());
    Map<String,Patient> patientMap = new HashMap<>();
    for(Patient patient : patients){
        patientMap.put(patient.getNationalCode(),patient);
    }
    ArrayList<Doctor> doctors = new ArrayList<>(DoctorDAO.findAllDoctors());
    Map<String,Doctor> doctorMap = new HashMap<>();
    for(Doctor doctor : doctors){
        doctorMap.put(doctor.getNationalCode(),doctor);
    }
    ArrayList<Department> departments = new ArrayList<>(DepartmentDAO.findAllDepartments());
    for(Department department : departments){
        List<String> doctorCodes = DepartmentDAO.findDoctorNationalCodesByDepartment(department.getName());
        ArrayList<Doctor> departmentDoctors = new ArrayList<>();
        for(String code : doctorCodes){
            Doctor doctor = doctorMap.get(code);
            if(doctor != null){
                departmentDoctors.add(doctor);
            }
        }
        List<String> patientCodes = DepartmentDAO.findPatientNationalCodesByDepartment(department.getName());
        ArrayList<Patient> departmentPatients = new ArrayList<>();
        for(String code : patientCodes){
            Patient patient = patientMap.get(code);
            if(patient != null){
                departmentPatients.add(patient);
            }
        }
        department.restoreMembersFromDatabase(departmentDoctors,departmentPatients);
    }
    ArrayList<Appointment> appointments = new ArrayList<>();
    Map<Integer,Appointment> appointmentMap = new HashMap<>();
    for(AppointmentRecord record : AppointmentDAO.findAllAppointments()){
        Patient patient = patientMap.get(record.getPatientNationalCode());
        Doctor doctor = doctorMap.get(record.getDoctorNationalCode());
        if(patient == null || doctor == null){
            System.out.println("Appointment skipped because patient or doctor was not found.");
            continue;
        }
        Appointment appointment = Appointment.restoreFromDatabase(
                        patient,
                        doctor,
                        record.getAppointmentDate(),
                        record.getAppointmentTime(),
                        record.isCompleted(),
                        record.isCancelled(),
                        record.getBookingCost());
        appointments.add(appointment);
        appointmentMap.put(record.getAppointmentId(),appointment);
    }
    ArrayList<Bill> bills = new ArrayList<>();
    for(BillRecord record : BillDAO.findAllBills()){
        Appointment appointment = appointmentMap.get(record.getAppointmentId());
        if(appointment == null){
            System.out.println("Bill skipped because appointment was not found.");
            continue;
        }
        Bill bill = Bill.restoreFromDatabase(appointment,record.getAmount(),record.isPaid());
        bills.add(bill);
    }
    return Hospital.restoreFromDatabase(budget,capacity,emergencyCost,patients,doctors,departments,appointments,bills);
}
}

