
package HospitalManagement.ui;
import HospitalManagement.model.Doctor;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.time.LocalTime;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
public class AddDoctorDialog extends JDialog{
    private final JTextField firstNameField;
    private final JTextField lastNameField;
    private final JTextField nationalCodeField;
    private final JTextField ageField;
    private final JTextField phoneField;
    private final JTextField specializationField;
    private final JTextField visitPriceField;
    private final JTextField capacityField;
    private final JTextField shiftStartField;
    private final JTextField shiftEndField;
    private final JButton saveButton;
    private final JButton cancelButton;
    private final DoctorCreationListener listener;
    private final Doctor doctorToEdit;
    public AddDoctorDialog(DoctorCreationListener listener){
        this(listener,null);
    }
    public AddDoctorDialog(DoctorCreationListener listener,Doctor doctorToEdit){
    this.listener = listener;
    this.doctorToEdit = doctorToEdit;
    setTitle("Add Doctor");
    setSize(500,600);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    setModal(true);
    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    firstNameField = new JTextField();
    lastNameField = new JTextField();
    nationalCodeField = new JTextField();
    ageField = new JTextField();
    phoneField = new JTextField();
    specializationField = new JTextField();
    visitPriceField = new JTextField();
    capacityField = new JTextField();
    shiftStartField = new JTextField();
    shiftEndField = new JTextField();
    if(doctorToEdit != null){
        firstNameField.setText(doctorToEdit.getFirstName());
        lastNameField.setText(doctorToEdit.getLastName());
        nationalCodeField.setText(doctorToEdit.getNationalCode());
        ageField.setText(String.valueOf(doctorToEdit.getAge()));
        phoneField.setText(doctorToEdit.getPhoneNumber());
        specializationField.setText(doctorToEdit.getSpecialization());
        visitPriceField.setText(String.valueOf(doctorToEdit.getVisitPrice()));
        capacityField.setText(String.valueOf(doctorToEdit.getDailyAppointmentCapacity()));
        shiftStartField.setText(doctorToEdit.getShiftStart().toString());
        shiftEndField.setText(doctorToEdit.getShiftEnd().toString());
        nationalCodeField.setEditable(false);
        }
    JPanel formPanel = new JPanel(new GridLayout(10,2,8,12));
    formPanel.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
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
    formPanel.add(new JLabel("Specialization:"));
    formPanel.add(specializationField);
    formPanel.add(new JLabel("Visit Price:"));
    formPanel.add(visitPriceField);
    formPanel.add(new JLabel("Daily Capacity:"));
    formPanel.add(capacityField);
    formPanel.add(new JLabel("Shift Start (HH:mm):"));
    formPanel.add(shiftStartField);
    formPanel.add(new JLabel("Shift End (HH:mm):"));
    formPanel.add(shiftEndField);
    add(formPanel,BorderLayout.CENTER);
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,15,10));
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(10,20,15,20));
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
        int age = Integer.parseInt( ageField.getText().trim());
        String phone = phoneField.getText();
        String specialization = specializationField.getText();
        double visitPrice = Double.parseDouble(visitPriceField.getText().trim());
        int capacity = Integer.parseInt(capacityField.getText().trim());
        LocalTime shiftStart = LocalTime.parse(shiftStartField.getText().trim());
        LocalTime shiftEnd = LocalTime.parse(shiftEndField.getText().trim());
        if(doctorToEdit == null){
            Doctor doctor = new Doctor(firstName,lastName,nationalCode,age,phone,specialization,visitPrice,capacity,shiftStart,shiftEnd);
            listener.doctorCreated(doctor);
            dispose();
        }
        else{
            doctorToEdit.updateDoctorInfo(firstName,lastName,age,phone,specialization,visitPrice,capacity,shiftStart,shiftEnd);
            listener.doctorUpdated(doctorToEdit);
            dispose();
        }
    }
    catch(NumberFormatException ex){
        JOptionPane.showMessageDialog(this,"Age, visit price and daily capacity must be valid numbers.","Invalid Number",JOptionPane.ERROR_MESSAGE);
    }
    catch(java.time.format.DateTimeParseException ex){
        JOptionPane.showMessageDialog(this,"Shift start and shift end must use HH:mm format.","Invalid Time",JOptionPane.ERROR_MESSAGE);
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