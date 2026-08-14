
package HospitalManagement.model;
public class Bill {
  private Patient patient;
  private Doctor doctor;
  private Appointment appointment;
  private double amount;
  private boolean paid;
public Bill(Appointment appointment){
    if(appointment == null)
        throw new IllegalArgumentException("appointment is null");
  this.appointment = appointment;
  doctor = appointment.getDoctor();
  patient = appointment.getPatient();
  amount = doctor.getVisitPrice();
    if(amount <= 0)
        throw new IllegalArgumentException("Visit price must be positive");
  paid = false;
}
public Patient getPatient(){
    return patient;
}
public Doctor getDoctor(){
    return doctor;
}
public Appointment getAppointment(){
    return appointment;
}
public double getAmount(){
    return amount;
}
public boolean isPaid(){
    return paid;
}
void setPaid(boolean paid){
    this.paid = paid;
}
public static Bill restoreFromDatabase(Appointment appointment,double amount,boolean paid){
    Bill bill = new Bill(appointment);
    if(amount <= 0)
        throw new IllegalArgumentException("Bill amount must be positive");
    bill.amount = amount;
    bill.paid = paid;
    return bill;
}
public String showInfo(){
    return "Bill Information\n" + "Patient: " + patient.getFirstName() + " " + patient.getLastName() + "\nDoctor: " + doctor.getFirstName() + " " + doctor.getLastName() + "\nAppointment Date: " + appointment.getDate() + "\nAppointment Time: " +appointment.getTime() + "\nAmount: " + amount + "\nPaid: " + paid;
}
}
