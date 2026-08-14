
package HospitalManagement.ui;
import HospitalManagement.model.Bill;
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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
public class RevenuePanel extends JPanel{
    private final Hospital hospital;
    private final JTable billsTable;
    private final JTextField searchField;
    private final JButton createBillButton;
    private final JButton payBillButton;
    private final JButton showAllButton;
    private final JButton showPaidButton;
    private final JButton showUnpaidButton;
    private final DefaultTableModel tableModel;
    private final ArrayList<Bill> displayedBills;
    private final JLabel budgetLabel;
public RevenuePanel(Hospital hospital){
    this.hospital = hospital;
    setLayout(new BorderLayout());
    setBackground(new Color(241,244,249));
    setBorder(BorderFactory.createEmptyBorder(30,35,30,35));
    tableModel = new DefaultTableModel(new String[]{"Patient","Doctor","Appointment Date","Appointment Time","Amount","Paid"},0);
    displayedBills = new ArrayList<>();
    billsTable = new JTable(tableModel);
    searchField = new JTextField();
    createBillButton = new JButton("Create Bill");
    payBillButton = new JButton("Pay Bill");
    showAllButton = new JButton("Show All");
    showPaidButton = new JButton("Paid");
    showUnpaidButton = new JButton("Unpaid");
    budgetLabel = new JLabel();
    styleButton(createBillButton);
    styleButton(payBillButton);
    styleButton(showAllButton);
    styleButton(showPaidButton);
    styleButton(showUnpaidButton);
    initializeComponents();
    searchBills("");
}
private void initializeComponents(){
    JLabel titleLabel = new JLabel("Billing & Revenue");
    titleLabel.setFont(new Font("SansSerif",Font.BOLD,27));
    titleLabel.setForeground(new Color(35,45,65));
    budgetLabel.setFont(new Font("SansSerif",Font.BOLD,16));
    budgetLabel.setForeground(new Color(35,45,65));
    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setOpaque(false);
    headerPanel.add(titleLabel,BorderLayout.WEST);
    headerPanel.add(budgetLabel,BorderLayout.EAST);
    add(headerPanel,BorderLayout.NORTH);
    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.setOpaque(false);
    searchField.setPreferredSize(new Dimension(250,35));
    searchField.setToolTipText("Search by patient or doctor name");
    searchField.getDocument().addDocumentListener(new DocumentListener(){
        @Override
        public void insertUpdate(DocumentEvent e){
            searchBills(searchField.getText());
        }
        @Override
        public void removeUpdate(DocumentEvent e){
            searchBills(searchField.getText());
        }
        @Override
        public void changedUpdate(DocumentEvent e){
            searchBills(searchField.getText());
        }
    });
    topPanel.add(searchField,BorderLayout.WEST);
    JPanel billActionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,10,0));
    billActionPanel.setOpaque(false);
    billActionPanel.add(createBillButton);
    billActionPanel.add(payBillButton);
    topPanel.add(billActionPanel,BorderLayout.EAST);
    JPanel mainContentPanel = new JPanel(new BorderLayout(0,20));
    mainContentPanel.setOpaque(false);
    mainContentPanel.add(topPanel,BorderLayout.NORTH);
    JScrollPane tableScrollPane = new JScrollPane(billsTable);
    billsTable.setFont(new Font("SansSerif",Font.PLAIN,14));
    billsTable.setRowHeight(30);
    billsTable.setIntercellSpacing(new Dimension(10,5));
    billsTable.setFillsViewportHeight(true);
    billsTable.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,14));
    billsTable.getTableHeader().setReorderingAllowed(false);
    billsTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    mainContentPanel.add(tableScrollPane,BorderLayout.CENTER);
    JPanel operationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,15,10));
    operationPanel.setOpaque(false);
    operationPanel.add(showPaidButton);
    operationPanel.add(showUnpaidButton);
    operationPanel.add(showAllButton);
    mainContentPanel.add(operationPanel,BorderLayout.SOUTH);
    add(mainContentPanel,BorderLayout.CENTER);
    showPaidButton.addActionListener(e -> {
        displayedBills.clear();
        for(Bill bill : hospital.getBills()){
            if(bill.isPaid()){
                displayedBills.add(bill);
            }
        }
        refreshTable();
    });
    showUnpaidButton.addActionListener(e -> {
        displayedBills.clear();
        for(Bill bill : hospital.getBills()){
            if(!bill.isPaid()){
                displayedBills.add(bill);
            }
        }
        refreshTable();
    });
    showAllButton.addActionListener(e -> {
        searchBills(searchField.getText());
    });
    createBillButton.addActionListener(e -> {
    CreateBillDialog dialog = new CreateBillDialog(hospital);
    dialog.setVisible(true);
    searchBills(searchField.getText());
});
    payBillButton.addActionListener(e -> {
    int selectedRow = billsTable.getSelectedRow();
    if(selectedRow == -1){
        JOptionPane.showMessageDialog(this,"Please select a bill first.");
        return;
    }
    Bill bill = displayedBills.get(selectedRow);
    boolean paid = hospital.payBill(bill.getAppointment());
    if(paid){
        JOptionPane.showMessageDialog(this,"Bill paid successfully.");
        searchBills(searchField.getText());
    }
    else{
        JOptionPane.showMessageDialog(this,"Bill could not be paid.Check patient balance or bill status.","Payment Failed",JOptionPane.ERROR_MESSAGE);
    }
});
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

    for(Bill bill : displayedBills){
        tableModel.addRow(new Object[]{
            bill.getPatient().getFirstName() + " " + bill.getPatient().getLastName(),
            bill.getDoctor().getFirstName() + " " + bill.getDoctor().getLastName(),
            bill.getAppointment().getDate(),
            bill.getAppointment().getTime(),
            bill.getAmount(),
            bill.isPaid()
        });
    }
    budgetLabel.setText("Hospital Budget: " + hospital.getBudget());
}
private void searchBills(String keyword){
    displayedBills.clear();
    for(Bill bill : hospital.getBills()){
        String patientName = bill.getPatient().getFirstName() + " " + bill.getPatient().getLastName();
        String doctorName = bill.getDoctor().getFirstName() + " " + bill.getDoctor().getLastName();
        if(patientName.toLowerCase().contains(keyword.toLowerCase())
                || doctorName.toLowerCase().contains(keyword.toLowerCase())){
            displayedBills.add(bill);
        }
    }
    refreshTable();
}
public void refreshData(){
    searchBills(searchField.getText());
}
}