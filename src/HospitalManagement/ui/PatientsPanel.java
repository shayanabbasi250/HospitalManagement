
package HospitalManagement.ui;
import HospitalManagement.model.Patient;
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
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import HospitalManagement.model.Hospital;
public class PatientsPanel extends JPanel implements PatientCreationListener{
    private final JTable patientsTable;
    private final JTextField searchField;
    private final JButton addButton;
    private final JButton updateButton;
    private final JButton deleteButton;
    private final JButton chargeBalanceButton;
    private final DefaultTableModel tableModel;
    private final Hospital hospital;
    private final ArrayList<Patient> displayedPatients;
    public PatientsPanel(Hospital hospital){
        this.hospital = hospital;
        setLayout(new BorderLayout());
        setBackground(new Color(241,244,249));
        setBorder(BorderFactory.createEmptyBorder(30,35,30,35));
        tableModel = new DefaultTableModel(new String[]{"Name","National Code",
                                           "Age","Phone","Balance"},0);
        displayedPatients = new ArrayList<>();
        patientsTable = new JTable(tableModel);
        searchField = new JTextField();
        addButton = new JButton("Add Patient");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        chargeBalanceButton = new JButton("Charge Balance");
        styleButton(addButton);
        styleButton(updateButton);
        styleButton(deleteButton);
        styleButton(chargeBalanceButton);
        initializeComponents();
        searchPatients(""); // so when we open panel it shows all the patients.
    }
private void initializeComponents(){
    JLabel titleLabel = new JLabel("Patients");
    titleLabel.setFont(new Font("SansSerif",Font.BOLD,27));
    titleLabel.setForeground(new Color(35,45,65));
    add(titleLabel,BorderLayout.NORTH);
    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.setOpaque(false);
    searchField.setPreferredSize(new Dimension(250,35));
    searchField.setToolTipText("Search by name, national code or phone number");
    searchField.getDocument().addDocumentListener(new DocumentListener(){
        @Override
        public void insertUpdate(DocumentEvent e) {
            searchPatients(searchField.getText());
        }
        @Override
        public void removeUpdate(DocumentEvent e) {
            searchPatients(searchField.getText());
        }
        @Override
        public void changedUpdate(DocumentEvent e) {
            searchPatients(searchField.getText());
        }
    });
    topPanel.add(searchField,BorderLayout.WEST);
    topPanel.add(addButton,BorderLayout.EAST);
    addButton.addActionListener(e -> {
        AddPatientDialog dialog = new AddPatientDialog(this);
        dialog.setVisible(true);
    });
    updateButton.addActionListener(e -> {
        int selectedRow = patientsTable.getSelectedRow();
        if(selectedRow == -1){
            javax.swing.JOptionPane.showMessageDialog(this, "Please select  a patient first.");
            return;
        }
        Patient patient = displayedPatients.get(selectedRow);
        AddPatientDialog dialog = new AddPatientDialog(this,patient);
        dialog.setVisible(true);
    });
    deleteButton.addActionListener(e -> {
        int selectedRow = patientsTable.getSelectedRow();
        if(selectedRow == -1){
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a patient first.");
            return;
        }
        int result = javax.swing.JOptionPane.showConfirmDialog(this,"Are you sure you want to delete this patient?","Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION);
        if(result == javax.swing.JOptionPane.YES_OPTION){
        Patient patientToDelete = displayedPatients.get(selectedRow);
        boolean removed = hospital.removePatientByNationalCode(patientToDelete.getNationalCode());
        if(removed){
        searchPatients(searchField.getText());}}
    });
    chargeBalanceButton.addActionListener(e -> {
    int selectedRow = patientsTable.getSelectedRow();
    if(selectedRow == -1){
        JOptionPane.showMessageDialog(this,"Please select a patient first.");
        return;
    }
    Patient patient = displayedPatients.get(selectedRow);
    String input = JOptionPane.showInputDialog(this,"Please enter the amount you want to charge:");
    if(input == null){
        return;
    }
    try{
        double amount = Double.parseDouble(input.trim());
        if(amount <= 0){
            JOptionPane.showMessageDialog(this,"Charge amount must be positive.","Invalid Amount",JOptionPane.ERROR_MESSAGE);
            return;
        }
        boolean charged = hospital.chargePatientBalance(patient.getNationalCode(),amount);
        if(charged){
            JOptionPane.showMessageDialog(this,"Patient balance charged successfully.");
            searchPatients(searchField.getText());
        }
        else{
            JOptionPane.showMessageDialog(this,"Patient balance could not be charged.","Charge Failed",JOptionPane.ERROR_MESSAGE);
        }
    }
    catch(NumberFormatException ex){
        JOptionPane.showMessageDialog(this,"Please enter a valid numeric amount.","Invalid Amount",JOptionPane.ERROR_MESSAGE);
    }
    });
    JPanel mainContentPanel = new JPanel(new BorderLayout(0,20));
    mainContentPanel.setOpaque(false);
    mainContentPanel.add(topPanel,BorderLayout.NORTH);
    JScrollPane tableScrollPane = new JScrollPane(patientsTable);
    patientsTable.setRowHeight(30);
    patientsTable.setIntercellSpacing(new Dimension(10,5));
    patientsTable.setFillsViewportHeight(true);
    patientsTable.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,14));
    patientsTable.getTableHeader().setReorderingAllowed(false); // so user can not move columns.
    patientsTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION); // user can select just one patient in a time.
    mainContentPanel.add(tableScrollPane,BorderLayout.CENTER);
    JPanel operationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,15,10));
    operationPanel.setOpaque(false);
    operationPanel.add(updateButton);
    operationPanel.add(deleteButton);
    operationPanel.add(chargeBalanceButton);
    mainContentPanel.add(operationPanel,BorderLayout.SOUTH);
    add(mainContentPanel,BorderLayout.CENTER);
}
private void styleButton(JButton button){
    button.setFont(new Font("SansSerif",Font.BOLD,14));
    button.setForeground(Color.WHITE);
    button.setBackground(new Color(42,62,110));
    button.setFocusPainted(false);
    button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
}
@Override
public void patientCreated(Patient patient){
    if(hospital.addPatient(patient)){
    searchPatients(searchField.getText());
    }}
@Override
public void patientUpdated(Patient patient){
    hospital.savePatientChanges(patient);
    searchPatients(searchField.getText());
    }
private void refreshTable(){
    tableModel.setRowCount(0); // delete all rows in jtable.
    for(Patient patient : displayedPatients){
        tableModel.addRow(new Object[]{
            patient.getFirstName() + " " 
          + patient.getLastName()
           ,patient.getNationalCode()
           ,patient.getAge()
           ,patient.getPhoneNumber()
           ,patient.getBalance()});
    }
}
private void searchPatients(String keyword){
    displayedPatients.clear();
    for(Patient patient : hospital.getPatients()){
        String fullName = patient.getFirstName() + " " + patient.getLastName();
        if(fullName.toLowerCase().contains(keyword.toLowerCase()) || patient.getNationalCode().contains(keyword) || patient.getPhoneNumber().contains(keyword)){
            displayedPatients.add(patient);
        }
    }
    refreshTable();
}
public void refreshData(){
    searchPatients(searchField.getText());
}
}
