
package HospitalManagement.ui;
import HospitalManagement.model.Patient;
public interface PatientCreationListener {
    void patientCreated(Patient patient);
    void patientUpdated(Patient patient);
}
