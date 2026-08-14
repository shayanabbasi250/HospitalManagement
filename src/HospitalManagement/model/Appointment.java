
package HospitalManagement.model;
import java.time.LocalDate;
import java.time.LocalTime;
public class Appointment {
  private Patient patient;
  private Doctor doctor;
  private LocalDate date;
  private LocalTime time;
  private boolean completed;
  private boolean cancelled;
  private double bookingCost;
public Appointment(Patient patient,Doctor doctor,LocalDate date,LocalTime time){
  if(patient == null)
      throw new IllegalArgumentException("Patient cannot be null");
  if(doctor == null)
      throw new IllegalArgumentException("Doctor cannot be null");
  if(date == null)
      throw new IllegalArgumentException("Date cannot be null");
  if(time == null)
      throw new IllegalArgumentException("Time cannot be null");
  this.patient = patient;
  this.doctor = doctor;
  this.date = date;
  this.time = time;
  completed = false;
  cancelled = false;
}
public Patient getPatient(){
    return patient;
}
public Doctor getDoctor(){
    return doctor;
}
public LocalDate getDate(){
    return date;
}
public LocalTime getTime(){
    return time;
}
void setTime(LocalTime time){
    if(time == null)
        throw new IllegalArgumentException("Time cannot be null");
    this.time = time;
}
public boolean isCompleted(){
    return completed;
}
void setCompleted(boolean completed){
    this.completed = completed;
}
public boolean isCancelled(){
    return cancelled;
}
void setCancelled(boolean cancelled){
    this.cancelled = cancelled;
}
public double getBookingCost(){
    return bookingCost;
}
void setBookingCost(double bookingCost){
    if(bookingCost < 0)
        throw new IllegalArgumentException("Booking cost cannot be negative");
    this.bookingCost = bookingCost;
}
public static Appointment restoreFromDatabase(Patient patient,Doctor doctor,
        LocalDate date,LocalTime time,boolean completed,
        boolean cancelled,double bookingCost){
    Appointment appointment = new Appointment(patient,doctor,date,time);
    appointment.completed = completed;
    appointment.cancelled = cancelled;
    appointment.bookingCost = bookingCost;
    return appointment;
}
@Override
public String toString(){
    return patient.getFirstName() + " " + patient.getLastName()
            + " - "
            + doctor.getFirstName() + " " + doctor.getLastName()
            + " - "
            + date + " " + time;
}
public String showInfo(){
    return "Appointment Information\n" + "Patient: " + patient.getFirstName() + " " + patient.getLastName() + "\nDoctor: " + doctor.getFirstName() + " " + doctor.getLastName() + "\nDate: " + date + "\nTime: " + time + "\nCompleted: " + completed + "\nCancelled: " + cancelled + "\nBookingCost: " + bookingCost;
}
}
