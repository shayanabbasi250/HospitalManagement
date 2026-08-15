
package HospitalManagement.ui;
import HospitalManagement.model.Department;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
public class AddDepartmentDialog extends JDialog{
    private final JTextField nameField;
    private final JTextField capacityField;
    private final JButton saveButton;
    private final JButton cancelButton;
    private final DepartmentCreationListener listener;
    private final Department departmentToEdit;
public AddDepartmentDialog(DepartmentCreationListener listener){
    this(listener,null);
}
public AddDepartmentDialog(DepartmentCreationListener listener, Department departmentToEdit){
    this.listener = listener;
    this.departmentToEdit = departmentToEdit;
    setTitle("Add Department");
    setSize(400,250);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    setModal(true);
    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    nameField = new JTextField();
    capacityField = new JTextField();
    if(departmentToEdit != null){
        nameField.setText(departmentToEdit.getName());
        capacityField.setText(String.valueOf(departmentToEdit.getCapacity()));
        nameField.setEditable(false); // because its primary key!
    }
    JPanel formPanel = new JPanel(new GridLayout(2,2,8,12));
    formPanel.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
    formPanel.add(new JLabel("Name:"));
    formPanel.add(nameField);
    formPanel.add(new JLabel("Capacity:"));
    formPanel.add(capacityField);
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
        String name = nameField.getText();
        int capacity = Integer.parseInt(capacityField.getText().trim());
        if(departmentToEdit == null){
            Department department = new Department(name,capacity);
            listener.departmentCreated(department);
        }
        else{
            departmentToEdit.updateDepartmentInfo(name,capacity);
            listener.departmentUpdated(departmentToEdit);
        }
        dispose();
    }
    catch(NumberFormatException ex){
        JOptionPane.showMessageDialog(this,"Capacity must be a valid number.","Invalid Capacity",JOptionPane.ERROR_MESSAGE);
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
