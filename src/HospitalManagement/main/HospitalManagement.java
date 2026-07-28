package HospitalManagement.main;
import HospitalManagement.model.Person;
import HospitalManagement.model.Patient;
import HospitalManagement.model.Doctor;
import HospitalManagement.model.Department;
import HospitalManagement.model.Hospital;
import HospitalManagement.model.MedicalRecord;
import HospitalManagement.model.Appointment;
import HospitalManagement.model.Bill;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;
public class HospitalManagement {
    public static void main(String[] args) {
    
    //Hospital hospital = new Hospital(200000000,80,200000);
    //Doctor a = new Doctor("ali","ahmadi","IRI203445",45,"09124332015","heart",1200000,10,LocalTime.of(10, 30),LocalTime.of(16, 30));
    //Doctor b = new Doctor("ayoob","khosravi","IRI243189",56,"09188531276","norology",800000,15,LocalTime.of(10, 0),LocalTime.of(18, 30));
    //System.out.println(a.showInfo());
    //System.out.println(b.showInfo());
    //Department c = new Department("inside",20);
    //c.addDoctor(a);
    //c.addDoctor(b);
    //System.out.println(c.showInfo());
    //hospital.addDepartment(c);
    //for( Doctor doctors : c.getDoctors()){
      //  System.out.println(doctors.showInfo());
    //}
    /*Patient d = new Patient("ahad","ahmadi","IRI985764",21,"09982312113","12232190",false);
    Patient e = new Patient("sara","rahimi","IRI222134",25,"09334519887","12232345",true);
    Department f = new Department("neurology",15);
    f.addPatient(e);
    f.addPatient(d);
    hospital.addDepartment(f);
    hospital.addDoctor(a);
    hospital.addDoctor(b);
    hospital.addPatient(d);
    hospital.addPatient(e);*/
    //for( Patient patients : f.getPatients())
    //{System.out.println(patients.showInfo());}
    //System.out.println(hospital.getDoctors().size());
    //System.out.println(hospital.getPatients().size());
    //System.out.println(hospital.getDepartments().size());
    //Appointment g = new Appointment(d,a,LocalDate.of(2026, 12, 5),LocalTime.of(14,30));
    //System.out.println(g.showInfo());
    //Bill h = new Bill(d,a,g);
    //System.out.println("");
    //System.out.println("");
    //System.out.println(h.showInfo());
    //hospital.addBill(h);
    //hospital.addAppointment(g);
    //System.out.println(hospital.getBills().size());
    //System.out.println(hospital.getAppointments().size());
    /*MedicalRecord i = new MedicalRecord("88776556","heart problem","medicine 1","rest well!");
    MedicalRecord j = new MedicalRecord("65748499","neck problem","medicine 2","sleep well!");
    d.setMedicalRecord(i);
    e.setMedicalRecord(j);*/
    //System.out.println(d.getMedicalRecord().showInfo());
    //System.out.println(d.addMedicalRecord(j));
    //System.out.println(d.getMedicalRecord().showInfo());
    //System.out.println(hospital.addPatient(null));
    //for(Patient patient : hospital.getPatients()){
    //    System.out.println(patient.showInfo());}
    //hospital.removePatientByNationalCode("IRI985764");
    //System.out.println();
    //for(Patient patienth : hospital.getPatients()){
    //    System.out.println(patienth.showInfo());
    //}
    //System.out.println();
    //hospital.updatePatientAge("IRI222134", 19);
    //for(Patient patienth : hospital.getPatients()){
      //  System.out.println(patienth.showInfo());
    //}
    //System.out.println(hospital.findPatientByNationalCode("IRI222134").showInfo());
    //System.out.println(hospital.findPatientByNationalCode("ABC"));
    //System.out.println(hospital.removePatientByNationalCode("ABC"));
    //System.out.println(hospital.updatePatientAge("ABC",20));
    //System.out.println();
    //System.out.println();
    //hospital.updateDoctorSpecialization("IRI203445","leg");
    //for( Doctor doctors : c.getDoctors()){
      //  System.out.println(doctors.showInfo());
    //}
    //hospital.addBudget(30000);
    //System.out.println(hospital.getBudget());
     /*   Hospital hospital = new Hospital(200000000, 2, 200000);

Doctor doctor = new Doctor(
        "Ali", "Ahmadi", "D1", 45,
        "09120000000", "Heart",
        1200000, 2,
        LocalTime.of(10, 0),
        LocalTime.of(16, 0)
);
check("Add doctor", hospital.addDoctor(doctor), true);
check("Add duplicate doctor", hospital.addDoctor(doctor), false);
check("Add null doctor", hospital.addDoctor(null), false);
check("Remove unknown doctor", hospital.removeDoctorByNationalCode("UNKNOWN"),false);
check(  "Update doctor age", hospital.updateDoctorAge("D1", 50),true);
System.out.println(doctor.getAge());
Patient patient = new Patient(
        "Sara", "Rahimi", "P1", 25,
        "09121111111", "F1", false
);

patient.setBalance(3000000);

check("Add patient", hospital.addPatient(patient), true);
check("Add duplicate patient", hospital.addPatient(patient), false);
check("Add null patient", hospital.addPatient(null), false);
        
        Hospital smallHospital = new Hospital(10000000, 1, 200000);

Patient normalPatient = new Patient(
        "A", "B", "P10", 20,
        "09120000001", "F10", false
);

Patient emergencyPatient = new Patient(
        "C", "D", "P11", 30,
        "09120000002", "F11", true
);

check(
    "Add normal patient",
    smallHospital.addPatient(normalPatient),
    true
);

check(
    "Reject normal patient when full",
    smallHospital.addPatient(
        new Patient("E", "F", "P12", 22,
                "09120000003", "F12", false)
    ),
    false
);

check(
    "Accept emergency patient when full",
    smallHospital.addPatient(emergencyPatient),
    true
);
        Department department = new Department("Heart", 1);

hospital.addDepartment(department);

check(
    "Assign doctor to department",
    hospital.assignDoctorToDepartment("D1", "Heart"),
    true
);

check(
    "Assign duplicate doctor",
    hospital.assignDoctorToDepartment("D1", "Heart"),
    false
);

check(
    "Assign patient to department",
    hospital.assignPatientToDepartment("P1", "Heart"),
    true
);

check(
    "Assign unknown patient",
    hospital.assignPatientToDepartment("UNKNOWN", "Heart"),
    false
);

check(
    "Remove unknown department",
    hospital.removeDepartmentByName("Unknown"),
    false
);
        hospital.addDepartment(null);
        Patient recordPatient = new Patient(
        "Reza", "Moradi", "P20", 33,
        "09123333333", "F20", false
);

MedicalRecord record1 = new MedicalRecord(
        "R1", "Heart problem",
        "Medicine 1", "Rest"
);

MedicalRecord record2 = new MedicalRecord(
        "R2", "Neck problem",
        "Medicine 2", "Physiotherapy"
);

check(
    "Add first medical record",
    recordPatient.addMedicalRecord(record1),
    true
);

check(
    "Add second medical record",
    recordPatient.addMedicalRecord(record2),
    false
);

check(
    "Add null medical record",
    recordPatient.addMedicalRecord(null),
    false
);
        LocalDate date = LocalDate.of(2026, 8, 10);

check(
    "Schedule valid appointment",
    hospital.scheduleAppointment(
            "D1",
            "P1",
            date,
            LocalTime.of(12, 0)
    ),
    true
);

System.out.println(hospital.getAppointments().size());
// باید یک باشد

System.out.println(patient.getBalance());
// باید 100000 کمتر شده باشد

check(
    "Doctor time conflict",
    hospital.scheduleAppointment(
            "D1", "P1",
            date, LocalTime.of(12, 0)
    ),
    false
);

check(
    "Appointment outside shift",
    hospital.scheduleAppointment(
            "D1", "P1",
            date, LocalTime.of(9, 0)
    ),
    false
);

check(
    "Null appointment date",
    hospital.scheduleAppointment(
            "D1", "P1",
            null, LocalTime.of(13, 0)
    ),
    false
);


Patient poorPatient = new Patient(
        "Poor", "Patient", "P30", 20,
        "09124444444", "F30", false
);

poorPatient.setBalance(50000);
hospital.addPatient(poorPatient);

check(
    "Insufficient balance",
    hospital.scheduleAppointment(
            "D1", "P30",
            date, LocalTime.of(13, 0)
    ),
    false
);
Appointment appointment =
        hospital.getAppointments().get(0);

check(
    "Create bill before completion",
    hospital.createBill(appointment),
    false
);

check(
    "Complete appointment",
    hospital.completeAppointment(appointment),
    true
);

check(
    "Complete appointment again",
    hospital.completeAppointment(appointment),
    false
);

check(
    "Create bill",
    hospital.createBill(appointment),
    true
);

check(
    "Create duplicate bill",
    hospital.createBill(appointment),
    false
);

System.out.println(hospital.getBills().size());
// باید 1 باشد

System.out.println(
    hospital.getBills().get(0).getAmount()
);
// باید برابر visitPrice پزشک باشد
double oldBudget = hospital.getBudget();
double oldBalance = patient.getBalance();
double billAmount = hospital.getBills().get(0).getAmount();

check(
    "Pay bill",
    hospital.payBill(appointment),
    true
);

System.out.println(
    hospital.getBudget() == oldBudget + billAmount
);
// باید true باشد

System.out.println(
    patient.getBalance() == oldBalance - billAmount
);
// باید true باشد

System.out.println(hospital.getBills().size());
// طبق کد فعلی باید صفر باشد

System.out.println(hospital.getAppointments().size());
// طبق کد فعلی باید صفر باشد

check(
    "Normal patient emergency appointment",
    hospital.emergencyAppointment(
            "P1", "D1",
            date, LocalTime.of(14, 0)
    ),
    false
);
Patient emergency = new Patient(
        "Emergency", "Patient", "E1", 35,
        "09125555555", "EF1", true
);
department.removePatientByNationalCode("P1");

double budget1 = hospital.getBudget();

System.out.println(hospital.checkDepartmentReward(department));
System.out.println(hospital.checkDepartmentReward(department));

System.out.println(hospital.getBudget() - budget1);
emergency.setBalance(5000000);
hospital.addPatient(emergency);
*/
        Hospital h = new Hospital(2000000000,20,100000);
        Doctor a = new Doctor("ali","ahmadi","IRI203445",45,"09124332015","heart",1200000,10,LocalTime.of(10, 30),LocalTime.of(19, 30));
        Doctor b = new Doctor("ayoob","khosravi","IRI243189",56,"09188531276","norology",800000,15,LocalTime.of(10, 0),LocalTime.of(18, 30));
        Patient d = new Patient("ahad","ahmadi","IRI985764",21,"09982312113","12232190",false);
        Patient e = new Patient("sara","rahimi","IRI222134",25,"09334519887","12232345",true);
        //Patient t = new Patient("sanam","rahmani","IRI985765",26,"09336759887","12232346",false);
        //Patient y = new Patient("sobhan","nemati","IRI985766",28,"09356898879","12232347",false);
        //System.out.println(d.getBalance());
        //System.out.println(e.getBalance());
        h.addDoctor(a);
        h.addDoctor(b);
        h.addPatient(d);
        h.addPatient(e);
        Department department1 = new Department("heart" , 10);
        Department department2 = new Department("neorology" , 5);
        h.addDepartment(department2);
        h.addDepartment(department1);
        h.assignDoctorToDepartment(a.getNationalCode(), "heart");
        h.assignDoctorToDepartment(b.getNationalCode(), "neorology");
        h.assignPatientToDepartment(d.getNationalCode(), "heart");
        h.assignPatientToDepartment(e.getNationalCode(), "neorology");
        //h.addPatient(t);
        //h.addPatient(y);
        LocalDate testDate = LocalDate.now();
        LocalTime testTime = LocalTime.now();
        h.chargePatientBalance("IRI985764", 10435670);
        h.chargePatientBalance("IRI222134", 1654327);
        //h.chargePatientBalance("IRI985765", 9876548);
        //h.chargePatientBalance("IRI985766", 6665430);
        System.out.println();
    System.out.println();
        System.out.println(e.getBalance());
        h.scheduleAppointment("IRI203445", "IRI985764", testDate, testTime.plusSeconds(3));
        //h.scheduleAppointment("IRI203445", "IRI985764", LocalDate.of(2027,02,11), LocalTime.of(14, 30));
        //h.scheduleAppointment("IRI203445", "IRI985765", LocalDate.of(2026,02,11), LocalTime.of(15, 30));
        //h.scheduleAppointment("IRI203445", "IRI985766", LocalDate.of(2026,02,11), LocalTime.of(16, 30));
        h.emergencyAppointment("IRI203445", "IRI222134", LocalDate.of(2027,02,11), LocalTime.of(14, 30));
           // System.out.println(h.getAppointments().size());
        System.out.println();
    System.out.println();
        System.out.println(e.getBalance());
        //System.out.println(d.getBalance());
        //h.emergencyAppointment("IRI222134", "IRI203445", LocalDate.of(2027,02,12),  LocalTime.of(14, 30));
        //System.out.println(e.getBalance());
        //h.emergencyAppointment("IRI222134", "IRI203445", LocalDate.of(2027,02,11),  LocalTime.of(14, 30));
        //System.out.println(e.getBalance());
        //for(Appointment appointment : h.getAppointments()){
        //System.out.println(appointment.getTime());}
        //System.out.println();
        //System.out.println();
        //System.out.println();
        Appointment appointment = h.findAppointment("IRI203445", "IRI985764", testDate, testTime.plusSeconds(3));
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();
        Appointment appointment1 = h.findAppointment("IRI203445", "IRI222134", LocalDate.of(2027,02,11), LocalTime.of(14, 30));
        /*Appointment appointment2 = h.findAppointment("IRI203445", "IRI985765", LocalDate.of(2026,02,11), LocalTime.of(15, 30));
        Appointment appointment3 = h.findAppointment("IRI203445", "IRI985766", LocalDate.of(2026,02,11), LocalTime.of(16, 30));
        h.cancelAppointment(appointment3);
        h.scheduleAppointment("IRI203445", "IRI985766", LocalDate.of(2027,02,11), LocalTime.of(16, 30));
        Appointment appointment4 = h.findAppointment("IRI203445", "IRI985766", LocalDate.of(2026,02,11), LocalTime.of(16, 30));*/
        
        //appointment.setCompleted(true);
        //appointment.setCancelled(true);
        //System.out.println(h.createBill(appointment));
        //System.out.println(h.createBill(appointment));
        //System.out.println(h.payBill(appointment));
        //System.out.println(h.payBill(appointment));
        //System.out.println(h.showHospitalInfo());
        System.out.println();
    System.out.println(appointment.showInfo());
    System.out.println();
    System.out.println();
    System.out.println(appointment1.showInfo());
    System.out.println();
    System.out.println();
    h.cancelAppointment(appointment1);
    System.out.println(e.getBalance());
    /*System.out.println(appointment2.showInfo());
    System.out.println();
    System.out.println(appointment4.showInfo());*/
    //System.out.println();
    //System.out.println();
    //System.out.println(y.getBalance());
    //System.out.println();
    h.completeAppointment(appointment);
    h.createBill(appointment);
    System.out.println("waiting appointments:");
    System.out.println();
    for(Appointment appointments : h.getWaitingAppointments()){
        System.out.println(appointments.showInfo());
        System.out.println();
    }
    System.out.println();
    System.out.println();
    System.out.println();
    for(Bill bills : h.getBills()){
        System.out.println(bills.showInfo());
    }
    System.out.println();
    //System.out.println(appointment.getPatient().getBalance());
    //System.out.println();
    System.out.println(h.payBill(appointment));
    System.out.println();
    System.out.println();
    System.out.println(h.dischargePatient("IRI985764"));
    System.out.println(h.checkDepartmentReward(department1));
    //System.out.println(appointment.getPatient().getBalance());
    //System.out.println();
    //System.out.println(h.dischargePatient(appointment.getPatient().getNationalCode()));*/
    }
public static void check(String testName, boolean actual, boolean expected){
    if(actual == expected)
        System.out.println(testName + ": PASS");
    else
        System.out.println(testName + ": FAIL" + " | expected: " + expected + " | actual: " + actual);
}
}
