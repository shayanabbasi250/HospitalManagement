
package HospitalManagement.database;
public class BillRecord{
    private final int billId;
    private final int appointmentId;
    private final double amount;
    private final boolean paid;
public BillRecord(int billId,int appointmentId,double amount,boolean paid){
    this.billId = billId;
    this.appointmentId = appointmentId;
    this.amount = amount;
    this.paid = paid;
}
public int getBillId(){
    return billId;
}
public int getAppointmentId(){
    return appointmentId;
}
public double getAmount(){
    return amount;
}
public boolean isPaid(){
    return paid;
}
public String showInfo(){
    return "Bill ID: " + billId
            + "\nAppointment ID: " + appointmentId
            + "\nAmount: " + amount
            + "\nPaid: " + paid;
}
}
