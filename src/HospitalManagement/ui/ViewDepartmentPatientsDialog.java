
package HospitalManagement.ui;
import HospitalManagement.model.Department;
import HospitalManagement.model.Patient;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
public class ViewDepartmentPatientsDialog extends JDialog{
    private final Department department;
    private final JTable patientsTable;
    private final DefaultTableModel tableModel;
    private final JButton closeButton;
public ViewDepartmentPatientsDialog(Department department){
    this.department = department;
    setTitle(department.getName() + " - Patients");
    setSize(650,400);
    setLocationRelativeTo(null);
    setLayout(new BorderLayout(0,15));
    setModal(true);
    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    tableModel = new DefaultTableModel(new String[]{
        "Name","National Code","Age","Phone","Balance"
    },0);
    patientsTable = new JTable(tableModel);
    patientsTable.setFont(new Font("SansSerif",Font.PLAIN,14));
    patientsTable.setRowHeight(30);
    patientsTable.setIntercellSpacing(new Dimension(10,5));
    patientsTable.setFillsViewportHeight(true);
    patientsTable.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,14));
    patientsTable.getTableHeader().setReorderingAllowed(false);
    for(Patient patient : department.getPatients()){
        tableModel.addRow(new Object[]{
            patient.getFirstName() + " " + patient.getLastName(),
            patient.getNationalCode(),
            patient.getAge(),
            patient.getPhoneNumber(),
            patient.getBalance()
        });
    }
    JScrollPane scrollPane = new JScrollPane(patientsTable);
    scrollPane.setBorder(BorderFactory.createEmptyBorder(15,15,0,15));
    add(scrollPane,BorderLayout.CENTER);
    closeButton = new JButton("Close");
    closeButton.addActionListener(e -> {
        dispose();
    });
    add(closeButton,BorderLayout.SOUTH);
}
}