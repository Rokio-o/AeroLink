package com.mycompany.airlinereservationsystem.view;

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
        public JLabel usernameLabel = new JLabel("Username");
        public JLabel emailLabel  = new JLabel ("Email Address");
        public JLabel passwordLabel = new JLabel("Password");
        public JLabel confirmPasswordLabel = new JLabel("Confirm Password");
        public JButton registerButton = new JButton("Register");
        public JButton resetButton = new JButton("Reset");
        public JButton backButton = new JButton ("Back");
        public JButton showButton = new JButton("Show");
        public JButton showConfirmButton = new JButton("Show");
        public JTextField nameField = new JTextField();
        public JTextField ageField= new JTextField();
        {
            ageField.setEditable(false);
            ageField.setBackground(new Color(240, 240, 240));
        }
        public JTextField contactNumTextField = new JTextField();
        public JTextField usernameTextField = new JTextField();
        public JTextField emailTextField = new JTextField();
        public JPasswordField passwordTextField = new JPasswordField();
        public JPasswordField confirmPasswordTextField = new JPasswordField();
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
        // Frame general properties - large fixed size
        setSize(800, 940);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Create an Account");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setResizable(true);
        
        // Create an account title and description - centered
        createTitle.setFont(new Font("Roboto", Font.BOLD, 32));
        createTitle.setForeground(new Color(37, 159, 222));
        createTitle.setBounds(250, 30, 300, 50);

        createDesc.setFont(new Font("Roboto", Font.PLAIN, 16));
        createDesc.setForeground(Color.GRAY);
        createDesc.setBounds(290, 80, 300, 30);

        // Name - first field
        nameLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        nameLabel.setBounds(150, 130, 500, 25);

        nameField.setBounds(150, 155, 500, 40);
        nameField.setFont(new Font("Roboto", Font.PLAIN, 16));
        addPlaceholder(nameField, "Enter your full name");

        // Email - second field
        emailLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        emailLabel.setBounds(150, 200, 500, 25);

        emailTextField.setFont(new Font("Roboto", Font.PLAIN, 16));
        emailTextField.setBounds(150, 225, 500, 40);
        addPlaceholder(emailTextField, "email@example.com");

        // Contact number - third field
        contactNumLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        contactNumLabel.setBounds(150, 270, 500, 25);

        contactNumTextField.setFont(new Font("Roboto", Font.PLAIN, 16));
        contactNumTextField.setBounds(150, 295, 240, 40);
        addPlaceholder(contactNumTextField, "09XXXXXXXXX (11 digits)");

        // Age - fourth field
        ageLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        ageLabel.setBounds(410, 270, 100, 25);

        ageField.setBounds(410, 295, 240, 40);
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
        birthdateLabel.setBounds(150, 340, 150, 25);

        monthDropdown.setFont(new Font("Roboto", Font.PLAIN, 16));
        monthDropdown.setBounds(150, 365, 130, 40);
        monthDropdown.setBackground(Color.WHITE);

        dayDropdown.setFont(new Font("Roboto", Font.PLAIN, 16));
        dayDropdown.setBounds(290, 365, 80, 40);
        dayDropdown.setBackground(Color.WHITE);

        yearsDropdown.setFont(new Font("Roboto", Font.PLAIN, 16));
        yearsDropdown.setBounds(380, 365, 70, 40);
        yearsDropdown.setBackground(Color.WHITE);

        // Add listeners to auto-compute age from birthdate
        java.awt.event.ItemListener birthdateListener = new java.awt.event.ItemListener() {
            @Override
            public void itemStateChanged(java.awt.event.ItemEvent e) {
                computeAge();
            }
        };
        monthDropdown.addItemListener(birthdateListener);
        dayDropdown.addItemListener(birthdateListener);
        yearsDropdown.addItemListener(birthdateListener);
        
        
        // Gender
            // Group genders
            genderGroup.add(maleRButton);
            genderGroup.add(femaleRButton);
            genderGroup.add(otherRButton);
            
         genderLabel.setFont(new Font("Roboto", Font.BOLD, 16));
         genderLabel.setBounds(150, 410, 100, 25);

         maleRButton.setFont(new Font("Roboto", Font.PLAIN, 16));
         maleRButton.setBackground(Color.WHITE);
         maleRButton.setBounds(150, 435, 100, 25);
         maleRButton.setActionCommand("Male");

         femaleRButton.setFont(new Font("Roboto", Font.PLAIN, 16));
         femaleRButton.setBackground(Color.WHITE);
         femaleRButton.setBounds(270, 435, 100, 25);
         femaleRButton.setActionCommand("Female");

         otherRButton.setFont(new Font("Roboto", Font.PLAIN, 16));
         otherRButton.setBackground(Color.WHITE);
         otherRButton.setBounds(390, 435, 100, 25);
         otherRButton.setActionCommand("Other");
         
        // Address
        addressLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        addressLabel.setBounds(150, 470, 100, 25);

        addressTextArea.setFont(new Font("Roboto", Font.PLAIN, 16));
        addressTextArea.setBounds(150, 495, 500, 50);
        addressTextArea.setBorder(new LineBorder(Color.LIGHT_GRAY));
        addressTextArea.setBackground(Color.WHITE);
        addressTextArea.setLineWrap(true);
        addressTextArea.setWrapStyleWord(true);
        addPlaceholder(addressTextArea, "Enter your address");

        // Username - eighth field
        usernameLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        usernameLabel.setBounds(150, 560, 500, 25);

        usernameTextField.setBounds(150, 585, 500, 40);
        usernameTextField.setFont(new Font("Roboto", Font.PLAIN, 16));
        addPlaceholder(usernameTextField, "Enter username (no spaces)");

        // Password - ninth field
        passwordLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        passwordLabel.setBounds(150, 630, 500, 25);

        passwordTextField.setFont(new Font("Roboto", Font.PLAIN, 16));
        passwordTextField.setBounds(150, 655, 400, 40);
        addPlaceholder(passwordTextField, "Enter password");

        // Password show button
        showButton.setBounds(560, 655, 90, 40);
        showButton.setForeground(new Color(28, 28, 28));
        showButton.setBackground(Color.WHITE);
        showButton.setFont(new Font("Roboto", Font.PLAIN, 14));
        showButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        showButton.setFocusable(false);

        // Confirm Password - tenth field
        confirmPasswordLabel.setFont(new Font("Roboto", Font.BOLD, 16));
        confirmPasswordLabel.setBounds(150, 700, 500, 25);

        confirmPasswordTextField.setFont(new Font("Roboto", Font.PLAIN, 16));
        confirmPasswordTextField.setBounds(150, 725, 400, 40);
        addPlaceholder(confirmPasswordTextField, "Confirm password");

        // Confirm Password show button
        showConfirmButton.setBounds(560, 725, 90, 40);
        showConfirmButton.setForeground(new Color(28, 28, 28));
        showConfirmButton.setBackground(Color.WHITE);
        showConfirmButton.setFont(new Font("Roboto", Font.PLAIN, 14));
        showConfirmButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        showConfirmButton.setFocusable(false);
        

        // Register button
        registerButton.setBounds(150, 800, 120, 45);
        registerButton.setBackground(new Color(37, 159, 222));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Roboto", Font.BOLD, 16));
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.setFocusable(false);
        
        // Reset button
        resetButton.setBounds(290, 800, 120, 45);
        resetButton.setBackground(Color.WHITE);
        resetButton.setFont(new Font("Roboto", Font.BOLD, 16));
        resetButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        resetButton.setFocusable(false);
        resetButton.setForeground(Color.BLACK);
        
        // Back button
        backButton.setBounds(530, 800, 120, 45);
        backButton.setBackground(Color.WHITE);
        backButton.setFont(new Font("Roboto", Font.BOLD, 16));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setFocusable(false);
        backButton.setForeground(Color.BLACK);
        
        // Adding components to frame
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
        add(usernameLabel);
        add(usernameTextField);
        add(passwordLabel);
        add(passwordTextField);
        add(showButton);
        add(confirmPasswordLabel);
        add(confirmPasswordTextField);
        add(showConfirmButton);
        add(nameLabel);
        add(nameField);
        add(emailLabel);
        add(emailTextField);
        add(contactNumLabel);
        add(contactNumTextField);
        add(ageLabel);
        add(ageField);
        add(registerButton);
        add(resetButton);
        add(backButton);

        // Prevent automatic focus on text fields
        setFocusable(true);
        requestFocusInWindow();

        setVisible(true);
        
    }

    // Helper method to add placeholder text to text fields
    private void addPlaceholder(final JTextField textField, final String placeholder) {
        textField.setText("  " + placeholder);
        textField.setForeground(new Color(180, 180, 180));

        textField.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (textField.getText().equals("  " + placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setText("  " + placeholder);
                    textField.setForeground(new Color(180, 180, 180));
                }
            }
        });
    }

    // Helper method to add placeholder text to text area
    private void addPlaceholder(final JTextArea textArea, final String placeholder) {
        textArea.setText("  " + placeholder);
        textArea.setForeground(new Color(180, 180, 180));

        textArea.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (textArea.getText().equals("  " + placeholder)) {
                    textArea.setText("");
                    textArea.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (textArea.getText().isEmpty()) {
                    textArea.setText("  " + placeholder);
                    textArea.setForeground(new Color(180, 180, 180));
                }
            }
        });
    }

    // Helper method to add placeholder text to password fields
    private void addPlaceholder(final JPasswordField passwordField, final String placeholder) {
        passwordField.setText("  " + placeholder);
        passwordField.setForeground(new Color(180, 180, 180));
        passwordField.setEchoChar((char) 0); // Show placeholder text

        passwordField.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (new String(passwordField.getPassword()).equals("  " + placeholder)) {
                    passwordField.setText("");
                    passwordField.setForeground(Color.BLACK);
                    passwordField.setEchoChar('*');
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (passwordField.getPassword().length == 0) {
                    passwordField.setText("  " + placeholder);
                    passwordField.setForeground(new Color(180, 180, 180));
                    passwordField.setEchoChar((char) 0);
                }
            }
        });
    }

    // Method to compute age from birthdate
    private void computeAge() {
        try {
            int day = Integer.parseInt((String) dayDropdown.getSelectedItem());
            String monthStr = (String) monthDropdown.getSelectedItem();
            int year = Integer.parseInt((String) yearsDropdown.getSelectedItem());

            // Convert month name to number
            java.text.DateFormatSymbols dfs = new java.text.DateFormatSymbols();
            String[] months = dfs.getMonths();
            int month = 0;
            for (int i = 0; i < months.length; i++) {
                if (months[i].equalsIgnoreCase(monthStr)) {
                    month = i + 1;
                    break;
                }
            }

            // Calculate age
            java.time.LocalDate birthdate = java.time.LocalDate.of(year, month, day);
            java.time.LocalDate today = java.time.LocalDate.now();
            int age = java.time.Period.between(birthdate, today).getYears();

            if (age >= 0) {
                ageField.setText(String.valueOf(age));
            } else {
                ageField.setText("");
            }
        } catch (Exception e) {
            ageField.setText("");
        }
    }

}
