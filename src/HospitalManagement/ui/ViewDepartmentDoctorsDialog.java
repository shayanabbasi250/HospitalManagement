
package HospitalManagement.ui;
import HospitalManagement.model.Department;
import HospitalManagement.model.Doctor;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
public class ViewDepartmentDoctorsDialog extends JDialog{
    private final Department department;
    private final JTable doctorsTable;
    private final DefaultTableModel tableModel;
    private final JButton closeButton;
public ViewDepartmentDoctorsDialog(Department department){
    this.department = department;
    setTitle(department.getName() + " - Doctors");
    setSize(650,400);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout(0,15));
    setModal(true);
    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    tableModel = new DefaultTableModel(new String[]{
        "Name","National Code","Specialization","Phone","Shift"
    },0);
    doctorsTable = new JTable(tableModel);
    doctorsTable.setFont(new Font("SansSerif",Font.PLAIN,14));
    doctorsTable.setRowHeight(30);
    doctorsTable.setIntercellSpacing(new Dimension(10,5));
    doctorsTable.setFillsViewportHeight(true);
    doctorsTable.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,14));
    doctorsTable.getTableHeader().setReorderingAllowed(false);
    for(Doctor doctor : department.getDoctors()){
        tableModel.addRow(new Object[]{
            doctor.getFirstName() + " " + doctor.getLastName(),
            doctor.getNationalCode(),
            doctor.getSpecialization(),
            doctor.getPhoneNumber(),
            doctor.getShiftStart() + " - " + doctor.getShiftEnd()
        });
    }
    JScrollPane scrollPane = new JScrollPane(doctorsTable);
    scrollPane.setBorder(BorderFactory.createEmptyBorder(15,15,0,15));
    add(scrollPane,BorderLayout.CENTER);
    closeButton = new JButton("Close");
    closeButton.addActionListener(e -> {
        dispose();
    });
    add(closeButton,BorderLayout.SOUTH);
}
}