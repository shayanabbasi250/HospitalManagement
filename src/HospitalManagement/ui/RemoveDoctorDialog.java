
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
public class RemoveDoctorDialog extends JDialog{
    private final Hospital hospital;
    private final Department department;
    private final JComboBox<Doctor> doctorComboBox;
    private final JButton removeButton;
    private final JButton cancelButton;
public RemoveDoctorDialog(Hospital hospital,Department department){
    this.hospital = hospital;
    this.department = department;
    setTitle("Remove Doctor");
    setSize(450,220);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    setModal(true);
    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    doctorComboBox = new JComboBox<>();
    removeButton = new JButton("Remove");
    cancelButton = new JButton("Cancel");
    for(Doctor doctor : department.getDoctors()){
        doctorComboBox.addItem(doctor);
    }
    JPanel formPanel = new JPanel(new GridLayout(2,1,8,10));
    formPanel.setBorder(BorderFactory.createEmptyBorder(25,25,15,25));
    formPanel.add(new JLabel("Select Doctor:"));
    formPanel.add(doctorComboBox);
    add(formPanel,BorderLayout.CENTER);
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,15,10));
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(5,20,15,20));
    buttonPanel.add(removeButton);
    buttonPanel.add(cancelButton);
    add(buttonPanel,BorderLayout.SOUTH);
    removeButton.addActionListener(e -> {
        Doctor doctor = (Doctor)doctorComboBox.getSelectedItem();
        if(doctor == null){
            JOptionPane.showMessageDialog(this,"No doctor is assigned to this department.");
            return;
        }
        boolean removed = hospital.removeDoctorFromDepartment(doctor.getNationalCode());
        if(removed){
            JOptionPane.showMessageDialog(this,"Doctor removed successfully.");
            dispose();
        }
        else{
            JOptionPane.showMessageDialog(this,"Doctor could not be removed.");
        }
    });
    cancelButton.addActionListener(e -> {
        dispose();
    });
}
}
