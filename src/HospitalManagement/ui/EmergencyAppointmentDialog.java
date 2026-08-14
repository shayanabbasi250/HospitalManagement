
package HospitalManagement.ui;
import HospitalManagement.model.Doctor;
import HospitalManagement.model.Hospital;
import HospitalManagement.model.Patient;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.LocalTime;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
public class EmergencyAppointmentDialog extends JDialog{
    private final Hospital hospital;
    private final JComboBox<Patient> patientComboBox;
    private final JComboBox<Doctor> doctorComboBox;
    private final JTextField dateField;
    private final JTextField timeField;
    private final JButton emergencyButton;
    private final JButton cancelButton;
public EmergencyAppointmentDialog(Hospital hospital){
    this.hospital = hospital;
    setTitle("Emergency Appointment");
    setSize(500,350);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    setModal(true);
    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    patientComboBox = new JComboBox<>();
    doctorComboBox = new JComboBox<>();
    dateField = new JTextField();
    timeField = new JTextField();
    emergencyButton = new JButton("Schedule Emergency");
    cancelButton = new JButton("Cancel");
    for(Patient patient : hospital.getPatients()){
        patientComboBox.addItem(patient);
    }
    for(Doctor doctor : hospital.getDoctors()){
        doctorComboBox.addItem(doctor);
    }
    JPanel formPanel = new JPanel(new GridLayout(4,2,8,12));
    formPanel.setBorder(BorderFactory.createEmptyBorder(25,25,20,25));
    formPanel.add(new JLabel("Patient:"));
    formPanel.add(patientComboBox);
    formPanel.add(new JLabel("Doctor:"));
    formPanel.add(doctorComboBox);
    formPanel.add(new JLabel("Date (yyyy-MM-dd):"));
    formPanel.add(dateField);
    formPanel.add(new JLabel("Time (HH:mm):"));
    formPanel.add(timeField);
    add(formPanel,BorderLayout.CENTER);
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,15,10));
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(5,20,15,20));
    buttonPanel.add(emergencyButton);
    buttonPanel.add(cancelButton);
    add(buttonPanel,BorderLayout.SOUTH);
    emergencyButton.addActionListener(e -> {
    Patient patient = (Patient)patientComboBox.getSelectedItem();
    Doctor doctor = (Doctor)doctorComboBox.getSelectedItem();
    if(patient == null || doctor == null){
        JOptionPane.showMessageDialog(this,"Patient or doctor is not available.","Missing Data",JOptionPane.ERROR_MESSAGE);
        return;
    }
    try{
        LocalDate date = LocalDate.parse(dateField.getText().trim());
        LocalTime time = LocalTime.parse(timeField.getText().trim());
        boolean scheduled = hospital.emergencyAppointment(doctor.getNationalCode(),patient.getNationalCode(),date,time);
        if(scheduled){
            JOptionPane.showMessageDialog(this,"Emergency appointment scheduled successfully.");
            dispose();
        }
        else{
            JOptionPane.showMessageDialog(this,
                    "Emergency appointment could not be scheduled. Check emergency status, balance, date, time and doctor's shift.",
                    "Scheduling Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    catch(java.time.format.DateTimeParseException ex){
        JOptionPane.showMessageDialog(this,"Please enter date as yyyy-MM-dd and time as HH:mm.","Invalid Date or Time",JOptionPane.ERROR_MESSAGE);
    }
    });
    cancelButton.addActionListener(e -> {
        dispose();
    });
}
}