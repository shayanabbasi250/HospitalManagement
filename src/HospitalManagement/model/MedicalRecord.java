
package HospitalManagement.model;
public class MedicalRecord {
  private final String recordId;
  private String diagnosis;
  private String treatment;
  private String notes;
public MedicalRecord(String recordId, String diagnosis, String treatment, String notes){
    if(recordId == null || recordId.trim().isEmpty())
        throw new IllegalArgumentException("Record Id is null or empty");
    if(diagnosis == null || diagnosis.trim().isEmpty())
        throw new IllegalArgumentException("Diagnosis is null or empty");
    if(treatment == null || treatment.trim().isEmpty())
        throw new IllegalArgumentException("Treatment is null or empty");
    if(notes == null)
        throw new IllegalArgumentException("Notes is null");
  this.recordId = recordId.trim();
  this.diagnosis = diagnosis.trim();
  this.treatment = treatment.trim();
  this.notes = notes.trim();
}
public String getRecordId(){
    return recordId;
}
public String getDiagnosis(){
    return diagnosis;
}
void setDiagnosis(String diagnosis){
    if(diagnosis == null || diagnosis.trim().isEmpty())
        throw new IllegalArgumentException("Diagnosis is null or empty");
    this.diagnosis = diagnosis.trim();
}
public String getTreatment(){
    return treatment;
}
void setTreatment(String treatment){
    if(treatment == null || treatment.trim().isEmpty())
        throw new IllegalArgumentException("Treatment is null or empty");
    this.treatment = treatment.trim();
}
public String getNotes(){
    return notes;
}
void setNotes(String notes){
    if(notes == null)
        throw new IllegalArgumentException("Notes is null");
    this.notes = notes.trim();
}
public String showInfo(){
    return "Medical record" +"\nRecordId: " + recordId + "\nDiagnosis: " + diagnosis + "\nTreatment: " + treatment + "\nNotes: " + notes;
}
}
