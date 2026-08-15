
package HospitalManagement.ui;
import HospitalManagement.model.Appointment;
import HospitalManagement.model.Hospital;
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
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
public class AppointmentsPanel extends JPanel{
    private final Hospital hospital;
    private final JTable appointmentsTable;
    private final JTextField searchField;
    private final JButton scheduleButton;
    private final JButton emergencyButton;
    private final JButton completeButton;
    private final JButton cancelButton;
    private final JButton showAllButton;
    private final JButton activeAppointmentsButton;
    private final DefaultTableModel tableModel;
    private final ArrayList<Appointment> displayedAppointments;
public AppointmentsPanel(Hospital hospital){
    this.hospital = hospital;
    setLayout(new BorderLayout());
    setBackground(new Color(241,244,249));
    setBorder(BorderFactory.createEmptyBorder(30,35,30,35));
    tableModel = new DefaultTableModel(new String[]{
        "Patient","Doctor","Date","Time","Booking Cost","Completed","Cancelled"
    },0);
    displayedAppointments = new ArrayList<>();
    appointmentsTable = new JTable(tableModel);
    searchField = new JTextField();
    scheduleButton = new JButton("Schedule Appointment");
    emergencyButton = new JButton("Emergency Appointment");
    completeButton = new JButton("Complete");
    cancelButton = new JButton("Cancel");
    showAllButton = new JButton("Show All");
    activeAppointmentsButton = new JButton("Active Appointments");
    styleButton(scheduleButton);
    styleButton(emergencyButton);
    styleButton(completeButton);
    styleButton(cancelButton);
    styleButton(showAllButton);
    styleButton(activeAppointmentsButton);
    initializeComponents();
    searchAppointments("");
    }
private void initializeComponents(){
    JLabel titleLabel = new JLabel("Appointments");
    titleLabel.setFont(new Font("SansSerif",Font.BOLD,27));
    titleLabel.setForeground(new Color(35,45,65));
    add(titleLabel,BorderLayout.NORTH);
    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.setOpaque(false);
    searchField.setPreferredSize(new Dimension(250,35));
    searchField.setToolTipText("Search by patient or doctor name");
    searchField.getDocument().addDocumentListener(new DocumentListener(){
    @Override
    public void insertUpdate(DocumentEvent e){
        searchAppointments(searchField.getText());
    }
    @Override
    public void removeUpdate(DocumentEvent e){
        searchAppointments(searchField.getText());
    }
    @Override
    public void changedUpdate(DocumentEvent e){
        searchAppointments(searchField.getText());
    }
    });
    topPanel.add(searchField,BorderLayout.WEST);
    JPanel schedulePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,10,0));
    schedulePanel.setOpaque(false);
    schedulePanel.add(scheduleButton);
    schedulePanel.add(emergencyButton);
    topPanel.add(schedulePanel,BorderLayout.EAST);
    scheduleButton.addActionListener(e -> {
    ScheduleAppointmentDialog dialog = new ScheduleAppointmentDialog(hospital);
    dialog.setVisible(true);  
    searchAppointments(searchField.getText());
    });
    emergencyButton.addActionListener(e -> {
    EmergencyAppointmentDialog dialog = new EmergencyAppointmentDialog(hospital);
    dialog.setVisible(true);
    searchAppointments(searchField.getText());
    });
    completeButton.addActionListener(e -> {
    int selectedRow = appointmentsTable.getSelectedRow();
    if(selectedRow == -1){
        javax.swing.JOptionPane.showMessageDialog(this,"Please select an appointment first.");
        return;
    }
    Appointment appointment = displayedAppointments.get(selectedRow);
    boolean completed = hospital.completeAppointment(appointment);
    if(completed){
        javax.swing.JOptionPane.showMessageDialog(this,"Appointment completed successfully.");
        searchAppointments(searchField.getText());
    }
    else{
        javax.swing.JOptionPane.showMessageDialog(this,"Appointment could not be completed.");
    }
    });
    cancelButton.addActionListener(e -> {
    int selectedRow = appointmentsTable.getSelectedRow();

    if(selectedRow == -1){
        javax.swing.JOptionPane.showMessageDialog(this,"Please select an appointment first.");
        return;
    }

    int result = javax.swing.JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to cancel this appointment?",
            "Confirm Cancel",
            javax.swing.JOptionPane.YES_NO_OPTION
    );

    if(result != javax.swing.JOptionPane.YES_OPTION)
        return;
    Appointment appointment = displayedAppointments.get(selectedRow);
    boolean cancelled = hospital.cancelAppointment(appointment);
    if(cancelled){
        javax.swing.JOptionPane.showMessageDialog(this,"Appointment cancelled successfully.");
        searchAppointments(searchField.getText());
    }
    else{
        javax.swing.JOptionPane.showMessageDialog(this,"Appointment could not be cancelled.");
    }
    });
    activeAppointmentsButton.addActionListener(e -> {
        displayedAppointments.clear();
        displayedAppointments.addAll(hospital.getWaitingAppointments());
        refreshTable();
    });
    showAllButton.addActionListener(e -> {
        searchAppointments(searchField.getText());
    });
    JPanel mainContentPanel = new JPanel(new BorderLayout(0,20));
    mainContentPanel.setOpaque(false);
    mainContentPanel.add(topPanel,BorderLayout.NORTH);
    JScrollPane tableScrollPane = new JScrollPane(appointmentsTable);
    appointmentsTable.setFont(new Font("SansSerif",Font.PLAIN,14));
    appointmentsTable.setRowHeight(30);
    appointmentsTable.setIntercellSpacing(new Dimension(10,5));
    appointmentsTable.setFillsViewportHeight(true);
    appointmentsTable.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,14));
    appointmentsTable.getTableHeader().setReorderingAllowed(false);
    appointmentsTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    mainContentPanel.add(tableScrollPane,BorderLayout.CENTER);
    JPanel operationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,15,10));
    operationPanel.setOpaque(false);
    operationPanel.add(completeButton);
    operationPanel.add(cancelButton);
    operationPanel.add(activeAppointmentsButton);
    operationPanel.add(showAllButton);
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
private void refreshTable(){
    tableModel.setRowCount(0);
    for(Appointment appointment : displayedAppointments){
        tableModel.addRow(new Object[]{
            appointment.getPatient().getFirstName() + " " + appointment.getPatient().getLastName(),
            appointment.getDoctor().getFirstName() + " " + appointment.getDoctor().getLastName(),
            appointment.getDate(),
            appointment.getTime(),
            appointment.getBookingCost(),
            appointment.isCompleted(),
            appointment.isCancelled()
        });
    }
}
private void searchAppointments(String keyword){
    displayedAppointments.clear();
    for(Appointment appointment : hospital.getAppointments()){
        String patientName = appointment.getPatient().getFirstName() + " " + appointment.getPatient().getLastName();
        String doctorName = appointment.getDoctor().getFirstName() + " " + appointment.getDoctor().getLastName();
        if(patientName.toLowerCase().contains(keyword.toLowerCase()) || doctorName.toLowerCase().contains(keyword.toLowerCase())){
            displayedAppointments.add(appointment);
        }
    }
    refreshTable();
}
}
