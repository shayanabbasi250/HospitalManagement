
package HospitalManagement.ui;
import HospitalManagement.model.Hospital;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class HospitalMainFrame extends JFrame {
    private static final Color SIDEBAR_COLOR = new Color(27, 42, 79);
    private static final Color MENU_BUTTON_COLOR = new Color(42, 62, 110);
    private static final Color BACKGROUND_COLOR = new Color(241, 244, 249);
    private static final Color TEXT_COLOR = new Color(35, 45, 65);
    private final JButton dashboardButton;
    private final JButton patientsButton;
    private final JButton doctorsButton;
    private final JButton appointmentsButton;
    private final JButton departmentsButton;
    private final JButton revenueButton;
    private final JButton exitButton;
    private final CardLayout contentCardLayout;
    private final JPanel contentPanel;
    private final Hospital hospital;
    private final PatientsPanel patientsPanel;
    private final RevenuePanel revenuePanel;
    private final JLabel patientCountLabel;
    private final JLabel doctorCountLabel;
public HospitalMainFrame(Hospital hospital) {
    this.hospital = hospital;
    setTitle("Hospital Management System");
    setSize(1180, 680);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);
    setResizable(false);
    setLayout(new BorderLayout());
    contentCardLayout = new CardLayout();
    contentPanel = new JPanel(contentCardLayout);
    dashboardButton = createMenuButton("Dashboard");
    patientsButton = createMenuButton("Patients");
    doctorsButton = createMenuButton("Doctors");
    appointmentsButton = createMenuButton("Appointments");
    departmentsButton = createMenuButton("Departments");
    revenueButton = createMenuButton("Revenue");
    exitButton = createMenuButton("Exit");
    patientCountLabel = new JLabel();
    doctorCountLabel = new JLabel();
    patientsPanel = new PatientsPanel(this.hospital);
    revenuePanel = new RevenuePanel(this.hospital);
    initializeComponents();
    initializeButtonActions();
    refreshDashboard();
    }
private void initializeComponents() {
    JPanel headerPanel = createHeaderPanel();
    JPanel sideMenuPanel = createSideMenuPanel();
    initializeContentPanel();
    add(headerPanel,BorderLayout.NORTH);
    add(sideMenuPanel,BorderLayout.WEST);
    add(contentPanel,BorderLayout.CENTER);
    }
private void initializeButtonActions() {
    dashboardButton.addActionListener(e -> {
        refreshDashboard();
        contentCardLayout.show(contentPanel,"DASHBOARD");});
    patientsButton.addActionListener(e -> {
        patientsPanel.refreshData();
        contentCardLayout.show(contentPanel,"PATIENTS");});
    doctorsButton.addActionListener(e -> {
        contentCardLayout.show(contentPanel,"DOCTORS");});
    appointmentsButton.addActionListener(e -> {
        contentCardLayout.show(contentPanel,"APPOINTMENTS");});
    departmentsButton.addActionListener(e -> {
        contentCardLayout.show(contentPanel,"DEPARTMENTS");});
    revenueButton.addActionListener(e -> {
        revenuePanel.refreshData();
        contentCardLayout.show(contentPanel,"REVENUE");});
    exitButton.addActionListener(e -> {
        System.exit(0);});
}
private JPanel createHeaderPanel() {
    JPanel headerPanel = new JPanel(new BorderLayout());
    headerPanel.setBackground(Color.WHITE);
    headerPanel.setPreferredSize(new Dimension(0,90));
    headerPanel.setBorder(BorderFactory.createEmptyBorder(18,28,18,28));
    JPanel titleContainer = new JPanel();
    titleContainer.setLayout(new BoxLayout(titleContainer,BoxLayout.Y_AXIS));
    titleContainer.setOpaque(false);
    JLabel titleLabel = new JLabel("Hospital Management System");
    titleLabel.setFont(new Font("SansSerif",Font.BOLD,25));
    titleLabel.setForeground(TEXT_COLOR);
    JLabel subtitleLabel = new JLabel("Management and monitoring panel");
    subtitleLabel.setFont(new Font("SansSerif",Font.PLAIN,13));
    subtitleLabel.setForeground(new Color(110,118,135));
    titleContainer.add(titleLabel);
    titleContainer.add(Box.createVerticalStrut(3));
    titleContainer.add(subtitleLabel);
    JLabel adminLabel = new JLabel("Administration Dashboard");
    adminLabel.setFont(new Font("SansSerif",Font.BOLD,14));
    adminLabel.setForeground(new Color(75,85,105));
    headerPanel.add(titleContainer,BorderLayout.WEST);
    headerPanel.add(adminLabel,BorderLayout.EAST);
        return headerPanel;
    }
private JPanel createSideMenuPanel() {
    JPanel sideMenuPanel = new JPanel();
    sideMenuPanel.setLayout(new BoxLayout(sideMenuPanel,BoxLayout.Y_AXIS));
    sideMenuPanel.setBackground(SIDEBAR_COLOR);
    sideMenuPanel.setPreferredSize(new Dimension(230,0));
    sideMenuPanel.setBorder(BorderFactory.createEmptyBorder(25,18,25,18));
    JLabel logoLabel = new JLabel("HMS");
    logoLabel.setFont(new Font("SansSerif",Font.BOLD,28));
    logoLabel.setForeground(Color.WHITE);
    logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    sideMenuPanel.add(logoLabel);
    sideMenuPanel.add(Box.createVerticalStrut(35));
    addButtonToMenu(sideMenuPanel,dashboardButton);
    addButtonToMenu(sideMenuPanel,patientsButton);
    addButtonToMenu(sideMenuPanel,doctorsButton);
    addButtonToMenu(sideMenuPanel,appointmentsButton);
    addButtonToMenu(sideMenuPanel,departmentsButton);
    addButtonToMenu(sideMenuPanel,revenueButton);
    sideMenuPanel.add(Box.createVerticalGlue());
    sideMenuPanel.add(exitButton);
    return sideMenuPanel;
    }
private JButton createMenuButton(String text){
    JButton button = new JButton(text);
    button.setFont(new Font("SansSerif",Font.BOLD,15));
    button.setForeground(Color.WHITE);
    button.setBackground(MENU_BUTTON_COLOR);
    button.setHorizontalAlignment(SwingConstants.LEFT);
    button.setFocusPainted(false);
    button.setBorderPainted(false);
    button.setBorder(BorderFactory.createEmptyBorder(0,18,0,10));
    button.setAlignmentX(Component.CENTER_ALIGNMENT);
    button.setMaximumSize(new Dimension(190,48));
    button.setPreferredSize(new Dimension(190,48));
    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    return button;
    }
private void addButtonToMenu(JPanel menuPanel,JButton button){
    menuPanel.add(button);
    menuPanel.add(Box.createVerticalStrut(11));
    }
private void initializeContentPanel() {
    contentPanel.setBackground(BACKGROUND_COLOR);
    contentPanel.add(createDashboardPanel(),"DASHBOARD");
    contentPanel.add(patientsPanel,"PATIENTS");
    contentPanel.add(new DoctorsPanel(this.hospital),"DOCTORS");
    contentPanel.add(new AppointmentsPanel(this.hospital),"APPOINTMENTS");
    contentPanel.add(new DepartmentsPanel(this.hospital),"DEPARTMENTS");
    contentPanel.add(revenuePanel,"REVENUE");
    }
private JPanel createDashboardPanel(){
    JPanel dashboardPanel = new JPanel(new BorderLayout(0,20));
    dashboardPanel.setBackground(BACKGROUND_COLOR);
    dashboardPanel.setBorder(BorderFactory.createEmptyBorder(30,35,30,35));
    JLabel dashboardTitle = new JLabel("Dashboard");
    dashboardTitle.setFont(new Font("SansSerif",Font.BOLD,27));
    dashboardTitle.setForeground(TEXT_COLOR);
    JPanel welcomePanel = new JPanel(new BorderLayout());
    welcomePanel.setBackground(Color.WHITE);
    welcomePanel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(220,225,235),1,true),
                            BorderFactory.createEmptyBorder(35,35,35,35)));
    JPanel welcomeTextPanel = new JPanel();
    welcomeTextPanel.setLayout(new BoxLayout(welcomeTextPanel,BoxLayout.Y_AXIS));
    welcomeTextPanel.setOpaque(false);
    JLabel welcomeLabel = new JLabel("Welcome to the hospital dashboard");
    welcomeLabel.setFont(new Font("SansSerif",Font.BOLD,22));
    welcomeLabel.setForeground(TEXT_COLOR);
    JLabel descriptionLabel = new JLabel("Select a section from the left menu to manage hospital information.");
    descriptionLabel.setFont(new Font("SansSerif",Font.PLAIN,15));
    descriptionLabel.setForeground(new Color(105,112,128));
    welcomeTextPanel.add(welcomeLabel);
    welcomeTextPanel.add(Box.createVerticalStrut(12));
    welcomeTextPanel.add(descriptionLabel);
    welcomePanel.add(welcomeTextPanel,BorderLayout.NORTH);
    JPanel statsPanel = new JPanel(new GridLayout(1,2,20,0));
    statsPanel.setOpaque(false);
    patientCountLabel.setFont(new Font("SansSerif",Font.BOLD,18));
    doctorCountLabel.setFont(new Font("SansSerif",Font.BOLD,18));
    patientCountLabel.setForeground(TEXT_COLOR);
    doctorCountLabel.setForeground(TEXT_COLOR);
    patientCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
    doctorCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
    JPanel patientCard = new JPanel(new BorderLayout());
    patientCard.setBackground(Color.WHITE);
    patientCard.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(220,225,235),1,true),BorderFactory.createEmptyBorder(25,25,25,25))
    );
    patientCard.add(patientCountLabel,BorderLayout.CENTER);
    JPanel doctorCard = new JPanel(new BorderLayout());
    doctorCard.setBackground(Color.WHITE);
    doctorCard.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(220,225,235),1,true),BorderFactory.createEmptyBorder(25,25,25,25))
    );
    doctorCard.add(doctorCountLabel,BorderLayout.CENTER);
    statsPanel.add(patientCard);
    statsPanel.add(doctorCard);
    JPanel dashboardContent = new JPanel(new BorderLayout(0,20));
    dashboardContent.setOpaque(false);
    dashboardContent.add(welcomePanel,BorderLayout.NORTH);
    dashboardContent.add(statsPanel,BorderLayout.CENTER);
    dashboardPanel.add(dashboardTitle,BorderLayout.NORTH);
    dashboardPanel.add(dashboardContent,BorderLayout.CENTER);    
    return dashboardPanel;
    }
private JPanel createPlaceholderPanel(String pageTitle){
    JPanel pagePanel = new JPanel(new BorderLayout());
    pagePanel.setBackground(BACKGROUND_COLOR);
    pagePanel.setBorder(BorderFactory.createEmptyBorder(30,35,30,35));
    JLabel pageLabel = new JLabel(pageTitle + " section will be created here.");
    pageLabel.setHorizontalAlignment(SwingConstants.CENTER);
    pageLabel.setFont(new Font("SansSerif",Font.BOLD,22));
    pageLabel.setForeground(TEXT_COLOR);
    pagePanel.add(pageLabel,BorderLayout.CENTER);
    return pagePanel;
    }
private void refreshDashboard(){
    patientCountLabel.setText(
            "Patients in hospital: " + hospital.getPatients().size()
    );

    doctorCountLabel.setText(
            "Doctors in hospital: " + hospital.getDoctors().size()
    );
}
}

