
package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame{
    // Components
    public JPanel rightPanel = new JPanel();
    public JPanel leftPanel = new JPanel();
    public JLabel brand = new JLabel("AeroLink");
    public JLabel titleLabel = new JLabel("Login");
    public JLabel usernameLabel = new JLabel("Username");
    public JLabel passwordLabel = new JLabel("Password");
    public JLabel createDescLabel = new JLabel("Don't have an account?");
    public JLabel motto = new JLabel("Your Trusted Airline Reservation System");
    public JTextField usernameField = new JTextField();
    public JPasswordField passwordField = new JPasswordField();
    public JButton forgotPassButton = new JButton("Forgot Password");
    public JButton loginButton = new JButton("Login");
    public JButton resetButton = new JButton("Reset");
    public JButton showButton = new JButton("Show");
    public JLabel createButton = new JLabel("<html><a  style ='color: #259fde; font-family: Roboto; font-size: 12px' href='#'>Create an Account</a></html>");
    
    public LoginView() {
    // Frame general properties - large fixed size
    setSize(1200, 700);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setTitle("Login to AeroLink");
    setLocationRelativeTo(null);
    setLayout(new BorderLayout());
    setResizable(true);

    // Right panel properties
    rightPanel.setLayout(null);
    rightPanel.setBackground(Color.WHITE);
    rightPanel.setPreferredSize(new Dimension(600, 700));

    // Left panel properties
    leftPanel.setLayout(null);
    leftPanel.setBackground(new Color(37, 159, 222));
    leftPanel.setPreferredSize(new Dimension(600, 700));

    // Add components
    setupLeftPanel();
    setupRightPanel();

    add(leftPanel, BorderLayout.WEST);
    add(rightPanel, BorderLayout.EAST);

    // Prevent automatic focus on text fields
    setFocusable(true);
    requestFocusInWindow();
}
    
    // Method for right panel
private void setupRightPanel() {
        // Title
        titleLabel.setFont(new Font("Roboto", Font.BOLD, 40));
        titleLabel.setBounds(250, 50, 300, 100);

        // Username and password fields
        usernameLabel.setFont(new Font("Roboto", Font.BOLD, 20));
        usernameLabel.setBounds(100, 180, 350, 30);
        usernameField.setBounds(230, 180, 260, 40);
        usernameField.setFont(new Font("Roboto", Font.PLAIN, 16));
        usernameField.setToolTipText("Enter username or email for passengers");
        addPlaceholder(usernameField, "Enter username or email");

        passwordLabel.setFont(new Font("Roboto", Font.BOLD, 20));
        passwordLabel.setBounds(100, 210, 100, 100);
        passwordField.setBounds(230, 240, 190, 40);
        passwordField.setFont(new Font("Roboto", Font.PLAIN, 16));
        addPlaceholder(passwordField, "Enter password");

        // Buttons
        loginButton.setBounds(100, 320, 180, 40);
        loginButton.setBackground(new Color(37, 159, 222));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Roboto", Font.BOLD, 16));
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setFocusable(false);

        resetButton.setBounds(310, 320, 180, 40);
        resetButton.setForeground(new Color(28, 28, 28));
        resetButton.setBackground(Color.WHITE);
        resetButton.setFont(new Font("Roboto", Font.BOLD, 16));
        resetButton.setFocusable(false);
        resetButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        showButton.setBounds(425, 240, 70, 40);
        showButton.setForeground(new Color(28, 28, 28));
        showButton.setBackground(Color.WHITE);
        showButton.setFont(new Font("Roboto", Font.PLAIN, 14));
        showButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        showButton.setFocusable(false);


        createDescLabel.setBounds(215, 410, 200, 30);
        createDescLabel.setFont(new Font("Roboto", Font.PLAIN, 16));

        createButton.setBounds (225, 430, 200, 30);
        createButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        createButton.setForeground(new Color(37, 159, 222));


        // Add to right panel
        rightPanel.add(titleLabel);
        rightPanel.add(usernameLabel);
        rightPanel.add(usernameField);
        rightPanel.add(passwordLabel);
        rightPanel.add(passwordField);
        rightPanel.add(loginButton);
        rightPanel.add(resetButton);
        rightPanel.add(createDescLabel);
        rightPanel.add(createButton);
        rightPanel.add(showButton);

    }
    
        // Method for left panel
        public void setupLeftPanel() {
        // Logo — try classpath resource first, then relative path fallback
        ImageIcon logoImage = null;
        boolean imageLoaded = false;

        try {
            java.net.URL imgUrl = getClass().getClassLoader().getResource("images/aerolink-logo.png");
            if (imgUrl != null) {
                logoImage = new ImageIcon(imgUrl);
                imageLoaded = logoImage.getImageLoadStatus() == MediaTracker.COMPLETE;
            }
            if (!imageLoaded) {
                // Relative path fallback (works when run from project root)
                logoImage = new ImageIcon("images/aerolink-logo.png");
                imageLoaded = logoImage.getImageLoadStatus() == MediaTracker.COMPLETE;
            }
        } catch (Exception e) {
            // Fall through to text fallback below
        }
        
        if (imageLoaded) {
            Image scaledImage = logoImage.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            JLabel logoImageLabel = new JLabel(new ImageIcon(scaledImage));
            logoImageLabel.setBounds(150, 80, 300, 300);
            leftPanel.add(logoImageLabel);
        } else {
            // Create a text fallback if image fails
            JLabel logoFallback = new JLabel("✈");
            logoFallback.setFont(new Font("Segoe UI Symbol", Font.BOLD, 150));
            logoFallback.setForeground(Color.WHITE);
            logoFallback.setBounds(150, 80, 300, 300);
            leftPanel.add(logoFallback);
        }

        // Brand and motto
        brand.setFont(new Font("Roboto", Font.BOLD, 45));
        brand.setForeground(Color.WHITE);
        brand.setBounds(185, 320, 300, 300);

        motto.setFont(new Font("Roboto", Font.PLAIN, 18));
        motto.setForeground(Color.WHITE);
        motto.setBounds(120, 360, 400, 300);

        leftPanel.add(brand);
        leftPanel.add(motto);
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

}
