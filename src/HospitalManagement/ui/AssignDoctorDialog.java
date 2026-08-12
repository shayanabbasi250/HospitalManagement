
package HospitalManagement.ui;
import HospitalManagement.model.Department;
import HospitalManagement.model.Doctor;
import HospitalManagement.model.Hospital;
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
public class AssignDoctorDialog extends JDialog{
    private final Hospital hospital;
    private final Department department;
    private final JComboBox<Doctor> doctorComboBox;
    private final JButton assignButton;
    private final JButton cancelButton;
public AssignDoctorDialog(Hospital hospital,Department department){
    this.hospital = hospital;
    this.department = department;
    setTitle("Assign Doctor");
    setSize(450,220);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    setModal(true);
    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    doctorComboBox = new JComboBox<>();
    assignButton = new JButton("Assign");
    cancelButton = new JButton("Cancel");
    for(Doctor doctor : hospital.getDoctors()){
        doctorComboBox.addItem(doctor);
    }
    JPanel formPanel = new JPanel(new GridLayout(2,1,8,10));
    formPanel.setBorder(BorderFactory.createEmptyBorder(25,25,15,25));
    formPanel.add(new JLabel("Select Doctor:"));
    formPanel.add(doctorComboBox);
    add(formPanel,BorderLayout.CENTER);
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,15,10));
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(5,20,15,20));
    buttonPanel.add(assignButton);
    buttonPanel.add(cancelButton);
    add(buttonPanel,BorderLayout.SOUTH);
    assignButton.addActionListener(e -> {
        Doctor doctor = (Doctor)doctorComboBox.getSelectedItem(); //casting.
        if(doctor == null){
            JOptionPane.showMessageDialog(this,"No doctor is available.");
            return;
        }
        boolean assigned = hospital.assignDoctorToDepartment(doctor.getNationalCode(),department.getName());
        if(assigned){
            JOptionPane.showMessageDialog(this,"Doctor assigned successfully.");
            dispose();
        }
        else{
            JOptionPane.showMessageDialog(this,"Doctor could not be assigned.");
        }
    });
    cancelButton.addActionListener(e -> {
        dispose();
    });
}
}