
package HospitalManagement.model;
import java.time.LocalTime;
public class Doctor extends Person{
  private String specialization;
  private double visitPrice;
  private int dailyAppointmentCapacity;
  private LocalTime shiftStart;
  private LocalTime shiftEnd;
public Doctor(String firstName, String lastName, String nationalCode, int age, String phoneNumber, String specialization, double visitPrice, int dailyAppointmentCapacity, LocalTime shiftStart, LocalTime shiftEnd){
  super(firstName,lastName,nationalCode,age,phoneNumber);
  if(specialization == null || specialization.trim().isEmpty())
      throw new IllegalArgumentException("Specialization is null or empty");
  if(visitPrice <= 0)
      throw new IllegalArgumentException("Visit price must be positive");
  if(dailyAppointmentCapacity <= 0)
      throw new IllegalArgumentException("Daily appointment capacity must be positive");
  if(shiftStart == null)
      throw new IllegalArgumentException("Shift start time is null");
  if(shiftEnd == null)
      throw new IllegalArgumentException("Shift end time is null");
  if(!shiftEnd.isAfter(shiftStart))
      throw new IllegalArgumentException("Shift end must be after shift start");
  this.specialization = specialization.trim();
  this.visitPrice = visitPrice;
  this.dailyAppointmentCapacity = dailyAppointmentCapacity;
  this.shiftStart = shiftStart;
  this.shiftEnd = shiftEnd;
}
public String getSpecialization(){
    return specialization;
}
void setSpecialization(String specialization){
    if(specialization == null || specialization.trim().isEmpty())
      throw new IllegalArgumentException("Specialization is null or empty");
    this.specialization = specialization.trim();
}
public double getVisitPrice(){
    return visitPrice;
}
void setVisitPrice(double visitPrice){
    if(visitPrice <= 0)
      throw new IllegalArgumentException("Visit price must be positive");
    this.visitPrice = visitPrice;
}
public int getDailyAppointmentCapacity(){
    return dailyAppointmentCapacity;
}
void setDailyAppointmentCapacity(int dailyAppointmentCapacity){
    if(dailyAppointmentCapacity <= 0)
      throw new IllegalArgumentException("Daily appointment capacity must be positive");
    this.dailyAppointmentCapacity = dailyAppointmentCapacity;
}
public LocalTime getShiftStart(){
    return shiftStart;
}
void setShiftStart(LocalTime shiftStart){
    if(shiftStart == null)
      throw new IllegalArgumentException("Shift start time is null");
    if(!shiftStart.isBefore(shiftEnd))
      throw new IllegalArgumentException("Shift start must be before shift end");
    this.shiftStart = shiftStart;
}
public LocalTime getShiftEnd(){
    return shiftEnd;
}
void setShiftEnd(LocalTime shiftEnd){
    if(shiftEnd == null)
      throw new IllegalArgumentException("Shift end time is null");
    if(!shiftEnd.isAfter(shiftStart))
      throw new IllegalArgumentException("Shift end must be after shift start");
    this.shiftEnd = shiftEnd;
}
public void updateDoctorInfo(String firstName,String lastName,int age,String phoneNumber,String specialization,double visitPrice
                                ,int dailyAppointmentCapacity,LocalTime shiftStart,LocalTime shiftEnd){
    setFirstName(firstName);
    setLastName(lastName);
    setAge(age);
    setPhoneNumber(phoneNumber);
    setSpecialization(specialization);
    setVisitPrice(visitPrice);
    setDailyAppointmentCapacity(dailyAppointmentCapacity);
    setShiftStart(shiftStart);
    setShiftEnd(shiftEnd);
}
@Override
public String toString(){
    return getFirstName() + " " + getLastName() + " - " + specialization;
}
@Override
public String showInfo(){
    return "Doctor Information\n" + super.showInfo() + "\nSpecialization: " + specialization + "\nVisitPrice: " + visitPrice + "\nDaily appointment capacity: " + dailyAppointmentCapacity + "\nShift start time: " + shiftStart + "\nShift end time: " + shiftEnd;
}
}
