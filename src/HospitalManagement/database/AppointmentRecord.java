
package HospitalManagement.database;
import java.time.LocalDate;
import java.time.LocalTime;
public class AppointmentRecord {
    private final int appointmentId;
    private final String patientNationalCode;
    private final String doctorNationalCode;
    private final LocalDate appointmentDate;
    private final LocalTime appointmentTime;
    private final boolean completed;
    private final boolean cancelled;
    private final double bookingCost;
public AppointmentRecord(int appointmentId,String patientNationalCode,String doctorNationalCode,LocalDate appointmentDate,LocalTime appointmentTime,boolean completed,boolean cancelled,double bookingCost){
    this.appointmentId = appointmentId;
    this.patientNationalCode = patientNationalCode;
    this.doctorNationalCode = doctorNationalCode;
    this.appointmentDate = appointmentDate;
    this.appointmentTime = appointmentTime;
    this.completed = completed;
    this.cancelled = cancelled;
    this.bookingCost = bookingCost;
    }
public int getAppointmentId() {
    return appointmentId;
}
public String getPatientNationalCode() {
    return patientNationalCode;
}
public String getDoctorNationalCode() {
    return doctorNationalCode;
}
public LocalDate getAppointmentDate() {
    return appointmentDate;
}
public LocalTime getAppointmentTime() {
    return appointmentTime;
}
public boolean isCompleted() {
    return completed;
}
public boolean isCancelled() {
    return cancelled;
}
public double getBookingCost() {
    return bookingCost;
}
public String showInfo() {
    return "Appointment ID: " + appointmentId
            + "\nPatient national code: "
            + patientNationalCode
            + "\nDoctor national code: "
            + doctorNationalCode
            + "\nDate: " + appointmentDate
            + "\nTime: " + appointmentTime
            + "\nCompleted: " + completed
            + "\nCancelled: " + cancelled
            + "\nBooking cost: " + bookingCost;
    }
}
