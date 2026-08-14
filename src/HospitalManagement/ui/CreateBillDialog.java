
package HospitalManagement.ui;
import HospitalManagement.model.Appointment;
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
public class CreateBillDialog extends JDialog{
    private final Hospital hospital;
    private final JComboBox<Appointment> appointmentComboBox;
    private final JButton createButton;
    private final JButton cancelButton;
public CreateBillDialog(Hospital hospital){
    this.hospital = hospital;
    setTitle("Create Bill");
    setSize(500,230);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    setModal(true);
    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    appointmentComboBox = new JComboBox<>();
    createButton = new JButton("Create Bill");
    cancelButton = new JButton("Cancel");
    for(Appointment appointment : hospital.getAppointments()){
        if(appointment.isCompleted() && !appointment.isCancelled()){
            appointmentComboBox.addItem(appointment);
        }
    }
    JPanel formPanel = new JPanel(new GridLayout(2,1,8,10));
    formPanel.setBorder(BorderFactory.createEmptyBorder(25,25,15,25));
    formPanel.add(new JLabel("Select Completed Appointment:"));
    formPanel.add(appointmentComboBox);
    add(formPanel,BorderLayout.CENTER);
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,15,10));
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(5,20,15,20));
    buttonPanel.add(createButton);
    buttonPanel.add(cancelButton);
    add(buttonPanel,BorderLayout.SOUTH);
    createButton.addActionListener(e -> {
        Appointment appointment = (Appointment)appointmentComboBox.getSelectedItem();
        if(appointment == null){
        JOptionPane.showMessageDialog(this,"No completed appointment is available.","No Appointment",JOptionPane.ERROR_MESSAGE);
            return;
        }
        boolean created = hospital.createBill(appointment);
        if(created){
            JOptionPane.showMessageDialog(this,"Bill created successfully.");
            dispose();
        }
    else{
        JOptionPane.showMessageDialog(this,"Bill could not be created.","Bill Creation Failed",JOptionPane.ERROR_MESSAGE);
        }});
    cancelButton.addActionListener(e -> {
        dispose();
    });
}
}