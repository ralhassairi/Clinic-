import java.awt.*;
import javax.swing.*;
import javax.swing.JFormattedTextField;
import java.io.*;
import java.net.Socket;
import java.time.LocalDate;
import com.formdev.flatlaf.FlatLightLaf;
import raven.datetime.DatePicker;



public class PatientGui extends JFrame{
    Color blue = new Color(36, 84, 164);
    Color background = new Color(245, 247, 251);
    
    CardLayout cardLayout;
    JPanel contentPanel;
    
    
    JTextField nameField, phoneField;
    JFormattedTextField dobField;
    DatePicker dobPicker;
    JTextField emailField, emergencyField;
    
    
    JComboBox<String> genderBox, bloodBox, chronicBox; //priorityBox;
    
    JTextField enqueueIdField;
    JComboBox<String> enqueuePriorityBox, doctorBox;
    
    JTextField searchField;
    
    public PatientGui(){
        setTitle("Smart Clinic");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setSize(960, 600);
        setLocationRelativeTo(null);
        
        setLayout(new BorderLayout());
        
        add(createHeader(), BorderLayout.NORTH);
        
        add(createSidebar(), BorderLayout.WEST);
        
        cardLayout = new CardLayout();
        
        contentPanel = new JPanel(cardLayout);
        
        contentPanel.add(createPatientTabs(), "Patients");
        contentPanel.add(createDoctorPanel(), "Doctors");
        
        
        
        add(contentPanel, BorderLayout.CENTER);
        
    }
    
    String sendToServer(String[] lines){
        try(Socket socket = new Socket("localhost",5000);
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))){
            for(String line : lines){
                out.println(line);
            }
            String reply = in.readLine();
            out.println("EXIT");
            return reply;
        }catch(IOException e){
            return "ERROR: Could not connect to server (" + e.getMessage() + ")";
        }
    }
    
    JPanel createHeader(){
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(blue);//خليها في بالك
        header.setPreferredSize(new Dimension(960, 50));
        
        JLabel title = new JLabel("  Smart Clinic  |  Appointment & Patient Queue Manager");
        
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        
        JLabel staff = new JLabel("Staff Workspace ");
        
        staff.setForeground(Color.WHITE);
        
        header.add(title, BorderLayout.WEST);
        header.add(staff, BorderLayout.EAST);
        
        return header;
       
    }
    
    JPanel createSidebar(){
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        
        sidebar.setBackground(Color.WHITE);
        sidebar.setPreferredSize(new Dimension(180, 550));
        
        JLabel navigation = new JLabel("  NAVIGATION");
        
        navigation.setFont(new Font("SansSerif", Font.BOLD, 12));
        navigation.setForeground(Color.GRAY);
        navigation.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        
        sidebar.add(navigation);
        
        JButton dashboardBtn = new JButton("Dashboard");
        JButton patientsBtn = new JButton("Patients");
        JButton doctorsBtn = new JButton("Doctors");
        JButton appointmentsBtn = new JButton("Appointments");
        JButton queueBtn = new JButton("Patient Queue");
        
        JButton[] allButtons = {dashboardBtn, patientsBtn, doctorsBtn, appointmentsBtn, queueBtn};
        
        for(JButton btn: allButtons){
            btn.setMaximumSize(new Dimension(180, 40));
            btn.setAlignmentX(Component.LEFT_ALIGNMENT);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.putClientProperty("FlatLaf.style", "borderWidth: 0; foucusWidth: 0;");
            sidebar.add(btn);
        }
        
            patientsBtn.addActionListener(e->{
                setActiveButton(patientsBtn, allButtons);
                cardLayout.show(contentPanel, "Patients");
            });
        
            doctorsBtn.addActionListener(e->{
                setActiveButton(doctorsBtn, allButtons);
                cardLayout.show(contentPanel, "Doctors");
            });
            
            setActiveButton(patientsBtn, allButtons);
            return sidebar;
        
            
            
    }
    
    void setActiveButton(JButton active, JButton[] allButtons){
        for(JButton btn: allButtons){
            if(btn==active){
                btn.setBackground(new Color(220, 232, 252));
                btn.setForeground(blue);
            }else{
                btn.setBackground(Color.WHITE);
                btn.setForeground(new Color(60, 70, 85));
            }
        }
    }    
     void showMessage(String message){
        JOptionPane.showMessageDialog(this, message);
    }
    
    
    JTabbedPane createPatientTabs(){
        JTabbedPane tabs = new JTabbedPane();
        
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        
        
        
        tabs.addTab("Register Patient", createRegistrationPanel() );
       // tabs.addTab("Enqueue Ptient", createEnqueuePanel());
        tabs.addTab("Search Patient",createSearchPanel());
        
        
        return tabs;
    }
    
    JPanel createField(String title, JComponent component){
        JPanel fieldPanel = new JPanel();
        fieldPanel.setLayout(new BoxLayout(fieldPanel, BoxLayout.Y_AXIS));
        fieldPanel.setBackground(Color.WHITE);
        
        JLabel label= new JLabel(title);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        
        Dimension fieldSize = new Dimension(260, 40);
        
        component.setFont(new Font("SansSerif", Font.BOLD, 16));
        component.setPreferredSize(fieldSize);
        component.setMinimumSize(fieldSize);
        component.setMaximumSize(fieldSize);
        
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        component.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        fieldPanel.add(label);
        fieldPanel.add(Box.createVerticalStrut(6));
        fieldPanel.add(component);
        
        return fieldPanel;
        
    }
    
    JPanel createRegistrationPanel(){
        JPanel panel = new JPanel(new BorderLayout());
        
        panel.setBackground(background);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        
        JLabel heading = new JLabel("Patient Registration");
        
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        
        JLabel description = new JLabel(
        "Create a patient record with contact, clinical, and priority details.");
        
        description.setForeground(Color.GRAY);
        
        JPanel headingPanel = new JPanel(new GridLayout(2,1));
        headingPanel.setOpaque(false);
        
        headingPanel.add(heading);
        headingPanel.add(description);
        
        panel.add(headingPanel, BorderLayout.NORTH);
        
        JPanel form = new JPanel();
        
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        
        nameField = new JTextField();
        dobField = new JFormattedTextField(); //خليها في بالك
        dobPicker = new DatePicker();
        dobPicker.setEditor(dobField);
        dobPicker.setCloseAfterSelected(true);
        phoneField = new JTextField();
        emailField = new JTextField();
        
        
        
        emergencyField = new JTextField();
        
        chronicBox = new JComboBox<>( new String[]{"None", "Diabetes", "Hypertesion", "Asthma", "Heart Disease", "Other"});
       
        genderBox = new JComboBox<>(
        new String[]{"Male", "Female"}
        );
        
        bloodBox = new JComboBox<>(
    new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"}
);
   
          
        
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(215, 222, 234)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        JLabel detailsLabel = new JLabel("Patient details");
        detailsLabel.setFont(new Font("SansSerif", Font.BOLD, 19));
        detailsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel detailsGrid = new JPanel(new GridLayout(2,3,15,15));
        detailsGrid.setBackground(Color.WHITE);
        detailsGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        detailsGrid.add(createField("Patient Name", nameField));
        detailsGrid.add(createField("Date of Birth", dobField));
        detailsGrid.add(createField("Gender", genderBox));
        detailsGrid.add(createField("Phone Number", phoneField));
        detailsGrid.add(createField("Email", emailField));
        detailsGrid.add(createField("Emergency Contact", emergencyField));
        
        JPanel line = new JPanel();
        line.setBackground(new Color(200,210,225));
        line.setPreferredSize(new Dimension(0, 1));
        line.setMinimumSize(new Dimension(0,1));
        line.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        line.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel medicalLabel = new JLabel("Medical record");
        medicalLabel.setFont(new Font("SansSerif", Font.BOLD, 19));
        medicalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel medicalGrid = new JPanel(new GridLayout(1,3,15,15));
        medicalGrid.setBackground(Color.WHITE);
        medicalGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        medicalGrid.add(createField("Chronic Conditions", chronicBox));
        medicalGrid.add(createField("Blood Type", bloodBox));
        medicalGrid.add(new JLabel());
        
        
        
        form.add(detailsLabel);
        form.add(Box.createVerticalStrut(10));
        form.add(detailsGrid);
        form.add(Box.createVerticalStrut(18));
        form.add(line);
        form.add(Box.createVerticalStrut(18));
        form.add(medicalLabel);
        form.add(Box.createVerticalStrut(10));
        form.add(medicalGrid);
        
        
             
       // priorityBox= new JComboBox<>(
       // new String[]{"Standard", "Urgent"}//خليه في بالك
       // );
        
       
        
        panel.add(form, BorderLayout.CENTER);
        
        JButton registerButton = new JButton("Register Patient");
        
        registerButton.setBackground(blue);
        registerButton.setForeground(Color.WHITE);
        
        JButton clearButton = new JButton("Clear Form");
        
        registerButton.addActionListener(e -> registerPatient());
        
        clearButton.addActionListener(e-> clearForm());
        
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        buttons.setOpaque(false);
        
        buttons.add(registerButton);
        buttons.add(clearButton);
        
        panel.add(buttons, BorderLayout.SOUTH);
        
        return panel;
        
        
    }
    
   
    
    void registerPatient(){
        
        LocalDate dob = dobPicker.getSelectedDate();
        
        if(nameField.getText().trim().isEmpty() || dob == null){
            showMessage("Please enter the missing information");
            return;
        }
        
        String reply = sendToServer(new String[]{
            "ADD_PATIENT",
            nameField.getText().trim(),
            phoneField.getText().trim(),
            emailField.getText().trim(),
            dob.toString(),
            (String) genderBox.getSelectedItem(),
            (String) chronicBox.getSelectedItem(),
            (String) bloodBox.getSelectedItem(),
            emergencyField.getText().trim()
            
        });
        
        showMessage(reply);
        if(reply != null && reply.startsWith("OK:")){
            clearForm();
        }
    }
    
      /*  JPanel createEnqueuePanel(){
            JPanel panel = new JPanel(new BorderLayout(15,15));
            
            panel.setBackground(background);
            panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
            
            JLabel heading = new JLabel("Enqueue Patient");
            
            heading.setFont(new Font("SansSerif", Font.BOLD, 22));
            
            JLabel description = new JLabel("Add and existing registered patient to the clinic queue.");
            
            description.setForeground(Color.GRAY);
            
            JPanel headingPanel = new JPanel(new GridLayout(2, 1));
            
            headingPanel.setOpaque(false);
            
            headingPanel.add(heading);
            headingPanel.add(description);
            
            panel.add(headingPanel, BorderLayout.NORTH);
            
            JPanel form = new JPanel (new GridLayout(3, 1, 10, 15));
            
            form.setBackground(Color.WHITE);
            
            form.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(215, 222, 234)),
                    BorderFactory.createEmptyBorder(20,20,20,20)));
            
            enqueueIdField = new JTextField();
            
            enqueuePriorityBox = new JComboBox<>(
                   new String[]{"Standard", "Urgent"});
            
            doctorBox = new JComboBox<>(
                   new String[]{"Dr. Ahmed", "Dr. Mohammed"});
            
            form.add(createField("Patient's ID", enqueueIdField));
            
            form.add(createField("Priority Level", enqueuePriorityBox));

        form.add(createField("Assign Doctor", doctorBox));

        panel.add(form, BorderLayout.CENTER);

        JButton enqueueButton = new JButton("Enqueue Patient");

        enqueueButton.setBackground(new Color(30, 145, 100));
        enqueueButton.setForeground(Color.WHITE);

        enqueueButton.addActionListener(e -> enqueuePatient());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));

        buttons.setOpaque(false);

        buttons.add(enqueueButton);

        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
            
        
        }
        
        void enqueuePatient(){
            if (enqueueIdField.getText().trim().isEmpty()){
                showMessage("Please enter the Patient ID.");
                return;
            }
            
            String reply = sendToServer(new String[]{
                "ENQUEUE",
                
                enqueueIdField.getText().trim(),((String) enqueuePriorityBox.getSelectedItem()).toUpperCase()});
            
            showMessage(reply);
            if(reply!= null && reply.startsWith("OK:")){
                enqueueIdField.setText("");
            }
        }*/
        
        JPanel createSearchPanel(){
            JPanel panel = new JPanel(new BorderLayout(15,15));
            
            panel.setBackground(background);
            panel.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
            
            JLabel heading = new JLabel("Search Patient");
            heading.setFont(new Font("SansSerif", Font.BOLD, 22));

           JLabel description = new JLabel(
            "Find an existing patient using their name or medical record number."
             );
            description.setForeground(Color.GRAY);

            JPanel headingPanel = new JPanel(new GridLayout(2, 1));
             headingPanel.setOpaque(false);
             headingPanel.add(heading);
             headingPanel.add(description);

             panel.add(headingPanel, BorderLayout.NORTH);

            JPanel searchForm = new JPanel(new BorderLayout(10, 15));
            searchForm.setBackground(Color.WHITE);

            searchForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 222, 234)),
                 BorderFactory.createEmptyBorder(20, 20, 20, 20)
             ));

             JLabel searchLabel = new JLabel("Patient Name or MRN");
             searchLabel.setFont(new Font("SansSarif", Font.BOLD, 14));

           searchField = new JTextField(25);
           searchField.setPreferredSize(new Dimension(300, 35));

           JButton searchButton = new JButton("Search");
           searchButton.setBackground(blue);
           searchButton.setForeground(Color.WHITE);
           searchButton.setPreferredSize(new Dimension(100, 35));

           searchButton.addActionListener(e -> searchPatient());

    
           JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
           searchRow.setBackground(Color.WHITE);

           searchRow.add(searchField);
           searchRow.add(searchButton);

          searchForm.add(searchLabel, BorderLayout.NORTH);
          searchForm.add(searchRow, BorderLayout.CENTER);

          panel.add(searchForm, BorderLayout.CENTER);

          return panel;
            
        }
        
        void searchPatient(){
            //منتساش اديره
        }
        
        
        JPanel createDoctorPanel(){
            DoctorGui doctorGui = new DoctorGui();
            
            return doctorGui.getDoctorPanel();
        }
    
    
    
    void clearForm(){
        nameField.setText("");
        dobPicker.clearSelectedDate();
        phoneField.setText("");
        emailField.setText("");
        emergencyField.setText("");
        

        chronicBox.setSelectedIndex(0);
        genderBox.setSelectedIndex(0);
        bloodBox.setSelectedIndex(0);
        //priorityBox.setSelectedIndex(0);
    }
    
    public static void main(String[] args){
        
        FlatLightLaf.setup();
        
        SwingUtilities.invokeLater(()->{
            new PatientGui().setVisible(true);
        });
    }
    
    
}