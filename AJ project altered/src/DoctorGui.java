import java.awt.*;
import javax.swing.*;
import javax.swing.*;
import java.time.LocalDate;
import raven.datetime.DatePicker;

public class DoctorGui{
    Color blue = new Color(36, 84, 164);
    Color background = new Color (245, 247, 251);
    
    JTextField nameField;
    JFormattedTextField dobField;//متنساش
    DatePicker dobPicker;
    JTextField licenseField;
    JTextField specializationField;
    JTextField phoneField;
    JTextField emailField;
    JTextField roomField;
    JTextField searchField;
    
    public JPanel getDoctorPanel(){
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(createDoctorTabs(), BorderLayout.CENTER);
        return mainPanel;
    }
    
    
    JTabbedPane createDoctorTabs(){
        
        JTabbedPane tabs = new JTabbedPane();
        
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        
        tabs.addTab("Register Doctor", createRegistrationPanel());
        tabs.addTab("Search Doctor", createSearchPanel());
        
        return tabs;
    }
    
    
    JPanel createField(String title, JComponent component){
        
        JPanel fieldPanel = new JPanel();
        fieldPanel.setLayout(new BoxLayout(fieldPanel, BoxLayout.Y_AXIS));
        fieldPanel.setBackground(Color.WHITE);
        
        JLabel label = new JLabel(title);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        
        Dimension fieldSize = new Dimension(260, 40);
        
        component.setFont(new Font("SansSerif", Font.BOLD, 18));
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
        
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        
        panel.setBackground(background);
        panel.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        
        JLabel heading = new JLabel("Register Doctor");
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        
        JLabel description = new JLabel("Add a new doctor to the clinic");
        
        description.setForeground(Color.GRAY);
        
        JPanel headingPanel = new JPanel(new GridLayout(2,1));
        headingPanel.setOpaque(false);
        
        headingPanel.add(heading);
        headingPanel.add(description);
        
        panel.add(headingPanel, BorderLayout.NORTH);
        
        JPanel form = new JPanel(new GridLayout(3,3,15,20));
        form.setBackground(Color.WHITE);
        
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215,222,234)),//متنساش 
                BorderFactory.createEmptyBorder(20,20,20,20)));
        
        nameField = new JTextField();
        dobField = new JFormattedTextField();
        dobPicker = new DatePicker();
        dobPicker.setEditor(dobField);
        dobPicker.setCloseAfterSelected(true);
        licenseField = new JTextField();
        specializationField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        roomField = new JTextField();
        
        form.add(createField("Doctor Name", nameField));
        form.add(createField("Date of Birth", dobField));
        form.add(createField("License Number", licenseField));
        form.add(createField("Specialization", specializationField));
        form.add(createField("Phone Number", phoneField));
        form.add(createField("Email Adress", emailField));
        form.add(createField("Room Number", roomField));
        
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(background);
        
        JButton registerButton = new JButton("Register Doctor");
        
        registerButton.setBackground(blue);
        registerButton.setForeground(Color.WHITE);
        
        JButton clearButton = new JButton("Clear Form");
        
        registerButton.addActionListener(e -> registerDoctor());
        
        clearButton.addActionListener(e-> clearForm());
        
        
        
        bottomPanel.add(registerButton);
        bottomPanel.add(clearButton);
        
        panel.add(bottomPanel, BorderLayout.SOUTH);
        panel.add(form, BorderLayout.CENTER);
        
      
        
        return panel;
        
    }
    
    JPanel createSearchPanel(){
        JPanel panel = new JPanel(new BorderLayout(15,15));
        
        panel.setBackground(background);
        panel.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        
        JLabel heading = new JLabel("Search Doctor");
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        
        JLabel description = new JLabel("Find an existing doctor using their name or license number.");
        
        description.setForeground(Color.GRAY);
        
        JPanel headingPanel = new JPanel(new GridLayout(2,1));
        headingPanel.setOpaque(false);
        
        headingPanel.add(heading);
        headingPanel.add(description);
        
        panel.add(headingPanel, BorderLayout.NORTH);
        
        JPanel searchForm = new JPanel(new BorderLayout(10,15));
        
        searchForm.setBackground(Color.WHITE);
        
        searchForm.setBorder(BorderFactory.createCompoundBorder(
                      BorderFactory.createLineBorder(new Color(215,222,234)),
                      BorderFactory.createEmptyBorder(20,20,20,20)));
        
        JLabel searchLabel = new JLabel("Doctor name or License Number");
        
        JTextField searchField = new JTextField(25);
        searchField.setPreferredSize(new Dimension(300, 35));
        
        JButton searchButton = new JButton("Search");
        
        searchButton.setBackground(blue);
        searchButton.setForeground(Color.WHITE);
        
        searchButton.addActionListener(e-> searchDoctor());
        
        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        
        searchRow.setBackground(Color.WHITE);
        
        searchRow.add(searchField);
        searchRow.add(searchButton);
        
        searchForm.add(searchLabel, BorderLayout.NORTH);
        searchForm.add(searchRow, BorderLayout.CENTER);
        
        panel.add(searchForm, BorderLayout.CENTER);
        
        return panel;
        
    }
    
    
    void registerDoctor(){
        //متنساش
    }
    
    void searchDoctor(){
        //متنساش
    }
    
    void clearForm(){
        nameField.setText("");
        dobPicker.clearSelectedDate();
        licenseField.setText("");
        specializationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        roomField.setText("");
    }
    
    
    
}