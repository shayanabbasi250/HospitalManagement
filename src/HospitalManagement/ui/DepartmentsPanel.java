
package HospitalManagement.ui;
import HospitalManagement.model.Hospital;
import HospitalManagement.model.Department;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
public class DepartmentsPanel extends JPanel implements DepartmentCreationListener{
    private final JTable departmentsTable;
    private final JTextField searchField;
    private final JButton addButton;
    private final JButton updateButton;
    private final JButton deleteButton;
    private final JButton assignDoctorButton;
    private final JButton assignPatientButton;
    private final JButton dischargePatientButton;
    private final JButton removeDoctorButton;
    private final JButton viewDoctorsButton;
    private final JButton viewPatientsButton;
    private final DefaultTableModel tableModel;
    private final Hospital hospital;
    private final ArrayList<Department> displayedDepartments;
public DepartmentsPanel(Hospital hospital){
    this.hospital = hospital;
    setLayout(new BorderLayout());
    setBackground(new Color(241,244,249));
    setBorder(BorderFactory.createEmptyBorder(30,35,30,35));
    tableModel = new DefaultTableModel(new String[]{"Name","Capacity","Patients","Doctors","Reward Available"},0);
    displayedDepartments = new ArrayList<>();
    departmentsTable = new JTable(tableModel);
    searchField = new JTextField();
    addButton = new JButton("Add Department");
    updateButton = new JButton("Update");
    deleteButton = new JButton("Delete");
    assignDoctorButton = new JButton("Assign Doctor");
    assignPatientButton = new JButton("Assign Patient");
    removeDoctorButton = new JButton("Remove Doctor");
    dischargePatientButton = new JButton("Discharge Patient");
    viewDoctorsButton = new JButton("View Doctors");
    viewPatientsButton = new JButton("View Patients");
    styleButton(addButton);
    styleButton(updateButton);
    styleButton(deleteButton);
    styleButton(assignDoctorButton);
    styleButton(assignPatientButton);
    styleButton(removeDoctorButton);
    styleButton(dischargePatientButton);
    styleButton(viewDoctorsButton);
    styleButton(viewPatientsButton);
    initializeComponents();
    searchDepartments("");
    }
private void initializeComponents(){
    JLabel titleLabel = new JLabel("Departments");
    titleLabel.setFont(new Font("SansSerif",Font.BOLD,27));
    titleLabel.setForeground(new Color(35,45,65));
    add(titleLabel,BorderLayout.NORTH);
    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.setOpaque(false);
    searchField.setPreferredSize(new Dimension(250,35));
    searchField.setToolTipText("Search by department name");
    searchField.getDocument().addDocumentListener(new DocumentListener(){
    @Override
    public void insertUpdate(DocumentEvent e){
        searchDepartments(searchField.getText());
    }
    @Override
    public void removeUpdate(DocumentEvent e){
        searchDepartments(searchField.getText());
    }
    @Override
    public void changedUpdate(DocumentEvent e){
        searchDepartments(searchField.getText());
    }
});
    topPanel.add(searchField,BorderLayout.WEST);
    topPanel.add(addButton,BorderLayout.EAST);
    addButton.addActionListener(e -> {
        AddDepartmentDialog dialog = new AddDepartmentDialog(this);
        dialog.setVisible(true);
    });
    updateButton.addActionListener(e -> {
    int selectedRow = departmentsTable.getSelectedRow();
    if(selectedRow == -1){
        javax.swing.JOptionPane.showMessageDialog(this,"Please select a department first.");
        return;
    }
    Department department = displayedDepartments.get(selectedRow);
    AddDepartmentDialog dialog = new AddDepartmentDialog(this,department);
    dialog.setVisible(true);
    });
    deleteButton.addActionListener(e -> {
    int selectedRow = departmentsTable.getSelectedRow();
    if(selectedRow == -1){
        javax.swing.JOptionPane.showMessageDialog(this,"Please select a department first.");
        return;
    }
    int result = javax.swing.JOptionPane.showConfirmDialog(this,"Are you sure you want to delete this department?","Confirm Delete",javax.swing.JOptionPane.YES_NO_OPTION);
    if(result == javax.swing.JOptionPane.YES_OPTION){
        Department departmentToDelete = displayedDepartments.get(selectedRow);
        boolean removed = hospital.removeDepartmentByName(departmentToDelete.getName());
        if(removed){
        searchDepartments(searchField.getText());
    }}
    });
    assignDoctorButton.addActionListener(e -> {
    int selectedRow = departmentsTable.getSelectedRow();
    if(selectedRow == -1){
        javax.swing.JOptionPane.showMessageDialog(this,"Please select a department first.");
        return;
    }
    Department department = displayedDepartments.get(selectedRow);
    AssignDoctorDialog dialog = new AssignDoctorDialog(hospital,department);
    dialog.setVisible(true);
    searchDepartments(searchField.getText());
    });
    assignPatientButton.addActionListener(e -> {
    int selectedRow = departmentsTable.getSelectedRow();
    if(selectedRow == -1){
        javax.swing.JOptionPane.showMessageDialog(this,"Please select a department first.");
        return;
    }
    Department department = displayedDepartments.get(selectedRow);
    AssignPatientDialog dialog = new AssignPatientDialog(hospital,department);
    dialog.setVisible(true);
    searchDepartments(searchField.getText());
    });
    removeDoctorButton.addActionListener(e -> {
    int selectedRow = departmentsTable.getSelectedRow();
    if(selectedRow == -1){
        javax.swing.JOptionPane.showMessageDialog(this,"Please select a department first.");
        return;
    }
    Department department = displayedDepartments.get(selectedRow);
    RemoveDoctorDialog dialog = new RemoveDoctorDialog(hospital,department);
    dialog.setVisible(true);
    searchDepartments(searchField.getText());
    });
    dischargePatientButton.addActionListener(e -> {
    int selectedRow = departmentsTable.getSelectedRow();
    if(selectedRow == -1){
        javax.swing.JOptionPane.showMessageDialog(this,"Please select a department first.");
        return;
    }
    Department department = displayedDepartments.get(selectedRow);
    DischargePatientDialog dialog = new DischargePatientDialog(hospital,department);
    dialog.setVisible(true);
    searchDepartments(searchField.getText());
    });
    viewDoctorsButton.addActionListener(e -> {
    int selectedRow = departmentsTable.getSelectedRow();
    if(selectedRow == -1){
        javax.swing.JOptionPane.showMessageDialog(this,"Please select a department first.");
        return;
    }
    Department department = displayedDepartments.get(selectedRow);
    ViewDepartmentDoctorsDialog dialog = new ViewDepartmentDoctorsDialog(department);
    dialog.setVisible(true);
    });
    viewPatientsButton.addActionListener(e -> {
    int selectedRow = departmentsTable.getSelectedRow();
    if(selectedRow == -1){
        javax.swing.JOptionPane.showMessageDialog(this,"Please select a department first.");
        return;
    }
    Department department = displayedDepartments.get(selectedRow);
    ViewDepartmentPatientsDialog dialog = new ViewDepartmentPatientsDialog(department);
    dialog.setVisible(true);
    });
    JPanel mainContentPanel = new JPanel(new BorderLayout(0,20));
    mainContentPanel.setOpaque(false);
    mainContentPanel.add(topPanel,BorderLayout.NORTH);
    JScrollPane tableScrollPane = new JScrollPane(departmentsTable);
    departmentsTable.setRowHeight(30);
    departmentsTable.setIntercellSpacing(new Dimension(10,5));
    departmentsTable.setFillsViewportHeight(true);
    departmentsTable.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,14));
    departmentsTable.getTableHeader().setReorderingAllowed(false);
    departmentsTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    mainContentPanel.add(tableScrollPane,BorderLayout.CENTER);
    JPanel operationPanel = new JPanel(new GridLayout(2,4,15,10));
    operationPanel.setOpaque(false);
    operationPanel.add(updateButton);
    operationPanel.add(deleteButton);
    operationPanel.add(assignDoctorButton);
    operationPanel.add(assignPatientButton);
    operationPanel.add(removeDoctorButton);
    operationPanel.add(dischargePatientButton);
    operationPanel.add(viewDoctorsButton);
    operationPanel.add(viewPatientsButton);
    mainContentPanel.add(operationPanel,BorderLayout.SOUTH);
    add(mainContentPanel,BorderLayout.CENTER);
    }
private void styleButton(JButton button){
    button.setFont(new Font("SansSerif",Font.BOLD,14));
    button.setForeground(Color.WHITE);
    button.setBackground(new Color(42,62,110));
    button.setFocusPainted(false);
    button.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));
    }
@Override
public void departmentCreated(Department department) {
    if(hospital.addDepartment(department)){
    searchDepartments(searchField.getText());
    }}
@Override
public void departmentUpdated(Department department) {
    searchDepartments(searchField.getText());    
    }
private void refreshTable(){
    tableModel.setRowCount(0);
    for(Department department : displayedDepartments){
        tableModel.addRow(new Object[]{
            department.getName(),
            department.getCapacity(),
            department.getPatients().size(),
            department.getDoctors().size(),
            department.isRewardAvailable()
        });
    }
}
private void searchDepartments(String keyword){
    displayedDepartments.clear();
    for(Department department : hospital.getDepartments()){
        if(department.getName().toLowerCase().contains(keyword.toLowerCase())){
            displayedDepartments.add(department);
        }
    }
    refreshTable();
}
}
