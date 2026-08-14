
package HospitalManagement.ui;
import HospitalManagement.model.Hospital;
import HospitalManagement.model.Doctor;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
public class DoctorsPanel extends JPanel implements DoctorCreationListener{
    private final JTable doctorsTable;
    private final JTextField searchField;
    private final JButton addButton;
    private final JButton updateButton;
    private final JButton deleteButton;
    private final DefaultTableModel tableModel;
    private final Hospital hospital;
    private final ArrayList<Doctor> displayedDoctors;
public DoctorsPanel(Hospital hospital){
    this.hospital = hospital;
    setLayout(new BorderLayout());
    setBackground(new Color(241,244,249));
    setBorder(BorderFactory.createEmptyBorder(30,35,30,35));
    tableModel = new DefaultTableModel(new String[]{"Name","National Code","Specialization","Phone","Visit Price","Capacity","Shift"},0);
    displayedDoctors = new ArrayList<>();
    doctorsTable = new JTable(tableModel);
    searchField =new JTextField();
    addButton = new JButton("Add Doctor");
    updateButton =  new JButton("Update");
    deleteButton = new JButton("Delete");
    styleButton(addButton);
    styleButton(updateButton);
    styleButton(deleteButton);
    initializeComponents();
    searchDoctors("");
}
private void initializeComponents(){
    JLabel titleLabel = new JLabel("Doctors");
    titleLabel.setFont(new Font("SansSerif",Font.BOLD,27));
    titleLabel.setForeground(new Color(35,45,65));
    add(titleLabel,BorderLayout.NORTH);
    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.setOpaque(false);
    searchField.setPreferredSize(new Dimension(250,35));
    searchField.setToolTipText("Search by name, national code, specialization or phone number");
    searchField.getDocument().addDocumentListener(new DocumentListener(){
    @Override
    public void insertUpdate(DocumentEvent e){
        searchDoctors(searchField.getText());
    }
    @Override
    public void removeUpdate(DocumentEvent e){
        searchDoctors(searchField.getText());
    }
    @Override
    public void changedUpdate(DocumentEvent e){
        searchDoctors(searchField.getText());
    }
    });
    topPanel.add(searchField,BorderLayout.WEST);
    topPanel.add(addButton,BorderLayout.EAST);
    addButton.addActionListener(e -> {
        AddDoctorDialog dialog = new AddDoctorDialog(this);
        dialog.setVisible(true);
    });
    updateButton.addActionListener(e -> {
        int selectedRow = doctorsTable.getSelectedRow();
        if(selectedRow == -1){
            javax.swing.JOptionPane.showMessageDialog(this,"Please select a doctor first.");
            return;
        }
    Doctor doctor = displayedDoctors.get(selectedRow);
    AddDoctorDialog dialog =  new AddDoctorDialog(this,doctor);
    dialog.setVisible(true);
    });
    deleteButton.addActionListener(e -> {
        int selectedRow = doctorsTable.getSelectedRow();
        if(selectedRow == -1){
            javax.swing.JOptionPane.showMessageDialog(this,"Please select a doctor first.");
            return;
        }
        int result = javax.swing.JOptionPane.showConfirmDialog(this,"Are you sure you want to delete this doctor?","Confirm Delete",javax.swing.JOptionPane.YES_NO_OPTION);
        if(result == javax.swing.JOptionPane.YES_OPTION){
            Doctor doctorToDelete = displayedDoctors.get(selectedRow);
            boolean removed = hospital.removeDoctorByNationalCode(doctorToDelete.getNationalCode());
            if(removed){
            searchDoctors(searchField.getText());
        }}
    });
    JPanel mainContentPanel = new JPanel(new BorderLayout(0,20));
    mainContentPanel.setOpaque(false);
    mainContentPanel.add(topPanel,BorderLayout.NORTH);
    JScrollPane tableScrollPane = new JScrollPane(doctorsTable);
    doctorsTable.setRowHeight(30);
    doctorsTable.setIntercellSpacing(new Dimension(10,5));
    doctorsTable.setFillsViewportHeight(true);
    doctorsTable.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,14));
    doctorsTable.getTableHeader().setReorderingAllowed(false);
    doctorsTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    mainContentPanel.add(tableScrollPane,BorderLayout.CENTER);
    JPanel operationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,15,10));
    operationPanel.setOpaque(false);
    operationPanel.add(updateButton);
    operationPanel.add(deleteButton);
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
    public void doctorCreated(Doctor doctor) {
        if(hospital.addDoctor(doctor)){
        searchDoctors(searchField.getText());
    }}

    @Override
    public void doctorUpdated(Doctor doctor) {
        hospital.saveDoctorChanges(doctor);
        searchDoctors(searchField.getText());
    }
private void refreshTable(){
    tableModel.setRowCount(0);
    for(Doctor doctor : displayedDoctors){
        tableModel.addRow(new Object[]{
                    doctor.getFirstName() + " "
                  + doctor.getLastName(),
                    doctor.getNationalCode(),
                    doctor.getSpecialization(),
                    doctor.getPhoneNumber(),
                    doctor.getVisitPrice(),
                    doctor.getDailyAppointmentCapacity(),
                    doctor.getShiftStart() + " - "
                  + doctor.getShiftEnd()});
    }
}
private void searchDoctors(String keyword){
    displayedDoctors.clear();
    for(Doctor doctor : hospital.getDoctors()){
    String fullName = doctor.getFirstName() + " " + doctor.getLastName();
    if(fullName.toLowerCase().contains(keyword.toLowerCase()) || doctor.getNationalCode().contains(keyword) 
            || doctor.getSpecialization().toLowerCase().contains(keyword.toLowerCase()) || doctor.getPhoneNumber().contains(keyword)){
        displayedDoctors.add(doctor);}
    }
    refreshTable();
    }

}
