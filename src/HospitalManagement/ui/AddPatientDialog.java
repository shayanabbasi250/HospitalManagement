
package HospitalManagement.ui;
import HospitalManagement.database.PatientDAO;
import HospitalManagement.model.Patient;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
public class AddPatientDialog extends JDialog{
    private final JTextField firstNameField;
    private final JTextField lastNameField;
    private final JTextField nationalCodeField;
    private final JTextField ageField;
    private final JTextField phoneField;
    private final JButton saveButton;
    private final JButton cancelButton;
    private final JCheckBox emergencyCheckBox;
    private final PatientCreationListener listener;
    private final Patient patientToEdit;
public AddPatientDialog(PatientCreationListener listener){
    this(listener,null);
    }
public AddPatientDialog(PatientCreationListener listener, Patient patientToEdit){
    this.listener = listener;
    this.patientToEdit = patientToEdit;
    setTitle("Add Patient");
    setSize(450,400);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    setModal(true); //user can not work with dialog and main frame at the same time.
    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE); //just close the jdialog 
    firstNameField = new JTextField();
    lastNameField = new JTextField();
    nationalCodeField = new JTextField();
    ageField = new JTextField();
    phoneField = new JTextField();
    emergencyCheckBox = new JCheckBox("Emergency Patient");
    if(patientToEdit != null){
        firstNameField.setText(patientToEdit.getFirstName());
        lastNameField.setText(patientToEdit.getLastName());
        nationalCodeField.setText(patientToEdit.getNationalCode());
        ageField.setText(String.valueOf(patientToEdit.getAge()));
        phoneField.setText(patientToEdit.getPhoneNumber());
        emergencyCheckBox.setSelected(patientToEdit.isEmergency());
        nationalCodeField.setEditable(false);
    }
    JPanel formPanel = new JPanel(new GridLayout(6,2,8,12));
    formPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
    formPanel.add(new JLabel("First Name:"));
    formPanel.add(firstNameField);
    formPanel.add(new JLabel("Last Name:"));
    formPanel.add(lastNameField);
    formPanel.add(new JLabel("National Code:"));
    formPanel.add(nationalCodeField);
    formPanel.add(new JLabel("Age:"));
    formPanel.add(ageField);
    formPanel.add(new JLabel("Phone:"));
    formPanel.add(phoneField);
    formPanel.add(new JLabel("Emergency"));
    formPanel.add(emergencyCheckBox);
    add(formPanel,BorderLayout.CENTER);
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,15,10));
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 15, 20));
    saveButton = new JButton("Save");
    cancelButton = new JButton("Cancel");
    buttonPanel.add(saveButton);
    buttonPanel.add(cancelButton);
    add(buttonPanel,BorderLayout.SOUTH);
    saveButton.addActionListener(e -> {
    try{
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String nationalCode = nationalCodeField.getText();
        int age = Integer.parseInt(ageField.getText().trim());
        String phone = phoneField.getText();
        boolean emergency = emergencyCheckBox.isSelected();
    if(patientToEdit == null){
        String fileNumber = PatientDAO.generateNextFileNumber();
    if(fileNumber == null){
        JOptionPane.showMessageDialog(this,"File number could not be generated.","Database Error",JOptionPane.ERROR_MESSAGE);
            return;}
        Patient patient = new Patient(firstName,lastName,nationalCode,age,phone,fileNumber,emergency);
        listener.patientCreated(patient);
        dispose();
        } else{
        patientToEdit.updatePersonalInfo(firstName,lastName,age,phone,emergency);
        listener.patientUpdated(patientToEdit);
        dispose();
        }
    }catch(NumberFormatException ex){
        JOptionPane.showMessageDialog(this,"Age must be a valid number.","Invalid Age",JOptionPane.ERROR_MESSAGE);
    }
    catch(IllegalArgumentException ex){
        JOptionPane.showMessageDialog(this,ex.getMessage(),"Invalid Input",JOptionPane.ERROR_MESSAGE);
    }
    });
    cancelButton.addActionListener(e -> {
        dispose();
    });
    }
}
