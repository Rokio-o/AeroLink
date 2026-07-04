package com.mycompany.airlinereservationsystem.view;
import com.mycompany.airlinereservationsystem.controller.LoginController;
import com.mycompany.airlinereservationsystem.controller.RegisterController;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.LineBorder;

public class RegisterView extends JFrame {
    // Main components
        public JLabel createTitle = new JLabel("Create an Account");
        public JLabel createDesc = new JLabel("Fill up the following to register");
        public JLabel nameLabel = new JLabel ("Name (Surname, Firstname, MI)");
        public JLabel ageLabel  = new JLabel ("Age");
        public JLabel birthdateLabel  = new JLabel ("Birthdate");
        public JLabel genderLabel  = new JLabel ("Gender");
        public JLabel addressLabel  = new JLabel ("Address");
        public JLabel contactNumLabel  = new JLabel ("Contact Number");
        public JLabel emailLabel  = new JLabel ("Email Address");
        public JLabel usernameLabel = new JLabel ("Username");
        public JLabel passwordLabel = new JLabel("Password");
        public JButton registerButton = new JButton("Register");
        public JButton resetButton = new JButton("Reset");
        public JButton backButton = new JButton ("Back");
        public JButton showButton = new JButton("Show");
        public JTextField nameField = new JTextField();
        public JTextField ageField= new JTextField();
        public JTextField contactNumTextField = new JTextField();
        public JTextField emailTextField = new JTextField();
        public JTextField usernameTextField = new JTextField();
        public JPasswordField passwordTextField = new JPasswordField();
        public String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December" };
        public String[] days = new String [31];
        public String [] years = new String [200];
        public JComboBox<String> monthDropdown = new JComboBox<>(months);
        public JComboBox<String> dayDropdown = new JComboBox<>(days);
        public JComboBox<String> yearsDropdown = new JComboBox<>(years);
        public JRadioButton maleRButton = new JRadioButton("Male");
        public JRadioButton femaleRButton = new JRadioButton("Female");
        public JRadioButton otherRButton = new JRadioButton("Other");
        public ButtonGroup genderGroup = new ButtonGroup();
        public JTextArea addressTextArea = new JTextArea();
          
    
    public RegisterView() {
        // Frame general properties
        setSize(680, 780);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Create an Account");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setResizable(false);
        
        // Create an account title and description
        createTitle.setFont(new Font("Roboto", Font.BOLD, 28));
        createTitle.setForeground(new Color(37, 159, 222));
        createTitle.setBounds(220, 40, 300, 40);
        
        createDesc.setFont(new Font("Roboto", Font.BOLD, 15));
        createDesc.setForeground(Color.BLACK);
        createDesc.setBounds(230, 85, 250, 20);
        
        // Name
        nameLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        nameLabel.setBounds(60, 150, 300, 20);
        
        nameField.setBounds(60, 180, 350, 40);
        nameField.setFont(new Font("Roboto", Font.PLAIN, 16));
        
 
        // Age
        ageLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        ageLabel.setBounds(450, 150, 300, 20);
        
        ageField.setBounds(450, 180, 150, 40);
        ageField.setFont(new Font("Roboto", Font.PLAIN, 16));
        
        // Birthdate
            // Combo box content
                // Days
                for (int  i = 0; i < 31; i++) {
                    days [i] = String.valueOf(i + 1);
                }
                dayDropdown = new JComboBox<>(days);

                // Years
                int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
                for (int i = 0; i < 200; i++) {
                    years[i] = String.valueOf(currentYear - i);
                }
                yearsDropdown = new JComboBox<>(years);
                
        birthdateLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        birthdateLabel.setBounds(60, 230, 200, 20);
        
        monthDropdown.setFont(new Font("Roboto", Font.PLAIN, 16));
        monthDropdown.setBounds(60, 260, 160, 40);
        monthDropdown.setBackground(Color.WHITE);

                
        dayDropdown.setFont(new Font("Roboto", Font.PLAIN, 16));
        dayDropdown.setBounds(240, 260, 160, 40);
        dayDropdown.setBackground(Color.WHITE);
        
                
        yearsDropdown.setFont(new Font("Roboto", Font.PLAIN, 16));
        yearsDropdown.setBounds(420, 260, 160, 40);
        yearsDropdown.setBackground(Color.WHITE);
        
        
        // Gender
            // Group genders
            genderGroup.add(maleRButton);
            genderGroup.add(femaleRButton);
            genderGroup.add(otherRButton);
            
         genderLabel.setFont(new Font("Roboto", Font.BOLD, 16));
         genderLabel.setBounds(60, 320, 100, 20);
         
         maleRButton.setFont(new Font("Roboto", Font.PLAIN, 16));
         maleRButton.setBackground(Color.WHITE);
         maleRButton.setBounds(60, 350, 100, 20);
         maleRButton.setActionCommand("Male");
         
         femaleRButton.setFont(new Font("Roboto", Font.PLAIN, 16));
         femaleRButton.setBackground(Color.WHITE);
         femaleRButton.setBounds(240, 350, 100, 20);
         femaleRButton.setActionCommand("Female");
         
         otherRButton.setFont(new Font("Roboto", Font.PLAIN, 16));
         otherRButton.setBackground(Color.WHITE);
         otherRButton.setBounds(420, 350, 100, 20);
         otherRButton.setActionCommand("Other");
         
        // Address
        addressLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        addressLabel.setBounds(60, 390, 100, 20);
        
        addressTextArea.setFont(new Font("Roboto", Font.PLAIN, 16));
        addressTextArea.setBounds(60, 420, 540, 40);
        addressTextArea.setBorder(new LineBorder(Color.BLACK));
        addressTextArea.setBackground(Color.WHITE);
        
        // Contact number
        contactNumLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        contactNumLabel.setBounds(60, 480, 150, 20);
        
        contactNumTextField.setFont(new Font("Roboto", Font.PLAIN, 16));
        contactNumTextField.setBounds(60, 510, 250, 40);
        
        // Email address
        emailLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        emailLabel.setBounds(350, 480, 150, 20);
        
        emailTextField.setFont(new Font("Roboto", Font.PLAIN, 16));
        emailTextField.setBounds(350, 510, 250, 40);
        
        // Username 
        usernameLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        usernameLabel.setBounds(60, 560, 150, 40);

        usernameTextField.setFont(new Font("Roboto", Font.BOLD, 16));
        usernameTextField.setBounds(60, 600, 250, 40);

        // Password
        passwordLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        passwordLabel.setBounds(350, 570, 150, 20);

        passwordTextField.setFont(new Font("Roboto", Font.BOLD, 16));
        passwordTextField.setBounds(350, 600, 180, 40);

        // Password show button
        showButton.setBounds(530, 600, 70, 40);
        showButton.setForeground(new Color(28, 28, 28));
        showButton.setBackground(Color.white);
        showButton.setFont((new Font("Roboto", Font.PLAIN, 14)));
        showButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        showButton.setFocusable(false);

        // Register button
        registerButton.setBounds(60, 670, 100, 40);
        registerButton.setBackground(new Color(37, 159, 222));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Robto", Font.BOLD, 16));
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.setFocusable(false);
        
        // Reset button
        resetButton.setBounds(180, 670, 100, 40);
        resetButton.setBackground(Color.WHITE);
        resetButton.setFont(new Font("Robto", Font.BOLD, 16));
        resetButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        resetButton.setFocusable(false);
        resetButton.setForeground(Color.BLACK);
        
        // Back button
        backButton.setBounds(500, 670, 100, 40);
        backButton.setBackground(Color.WHITE);
        backButton.setFont(new Font("Robto", Font.BOLD, 16));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setFocusable(false);
        backButton.setForeground(Color.BLACK);
        
        // Adding components to the frame
        add(createTitle);
        add(createDesc);
        add(nameLabel);
        add(nameField);
        add(ageLabel);
        add(ageField);
        add(birthdateLabel);
        add(monthDropdown);
        add(dayDropdown);
        add(yearsDropdown);
        add(genderLabel);
        add(maleRButton);
        add(femaleRButton);
        add(otherRButton);
        add(addressLabel);
        add(addressTextArea);
        add(contactNumLabel);
        add(contactNumTextField);
        add(emailLabel);
        add(emailTextField);
        add(registerButton);
        add(resetButton);
        add(backButton);
        add(usernameLabel);
        add(usernameTextField);
        add(passwordLabel);
        add(passwordTextField);
        add(showButton);
       
        setVisible(true);
        
    }
    
}
