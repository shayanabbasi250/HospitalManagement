
package HospitalManagement.database;
public class HospitalStateRecord{
    private final double budget;
    private final int capacity;
    private final double emergencyCost;
public HospitalStateRecord(double budget,int capacity,double emergencyCost){
    this.budget = budget;
    this.capacity = capacity;
    this.emergencyCost = emergencyCost;
}
public double getBudget(){
    return budget;
}
public int getCapacity(){
    return capacity;
}
public double getEmergencyCost(){
    return emergencyCost;
}
}