
package HospitalManagement.ui;
import HospitalManagement.model.Department;
import HospitalManagement.model.Hospital;
import HospitalManagement.model.Patient;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
public class DischargePatientDialog extends JDialog{
    private final Hospital hospital;
    private final Department department;
    private final JComboBox<Patient> patientComboBox;
    private final JButton dischargeButton;
    private final JButton cancelButton;
public DischargePatientDialog(Hospital hospital,Department department){
    this.hospital = hospital;
    this.department = department;
    setTitle("Discharge Patient");
    setSize(450,220);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    setModal(true);
    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    patientComboBox = new JComboBox<>();
    dischargeButton = new JButton("Discharge");
    cancelButton = new JButton("Cancel");
    for(Patient patient : department.getPatients()){
        patientComboBox.addItem(patient);
    }
    JPanel formPanel = new JPanel(new GridLayout(2,1,8,10));
    formPanel.setBorder(BorderFactory.createEmptyBorder(25,25,15,25));
    formPanel.add(new JLabel("Select Patient:"));
    formPanel.add(patientComboBox);
    add(formPanel,BorderLayout.CENTER);
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,15,10));
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(5,20,15,20));
    buttonPanel.add(dischargeButton);
    buttonPanel.add(cancelButton);
    add(buttonPanel,BorderLayout.SOUTH);
    dischargeButton.addActionListener(e -> {
        Patient patient = (Patient)patientComboBox.getSelectedItem();
        if(patient == null){
            JOptionPane.showMessageDialog(this,"No patient is assigned to this department.");
            return;
        }
        boolean discharged = hospital.dischargePatient(patient.getNationalCode());
        if(discharged){
            JOptionPane.showMessageDialog(this,"Patient discharged successfully.");
            dispose();
        }
        else{
            JOptionPane.showMessageDialog(this,"Patient could not be discharged.");
        }
    });
    cancelButton.addActionListener(e -> {
        dispose();
    });
}
}