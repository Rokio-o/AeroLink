package com.mycompany.airlinereservationsystem.controller;
import com.mycompany.airlinereservationsystem.model.LoginModel;
import com.mycompany.airlinereservationsystem.view.LoginView;
import com.mycompany.airlinereservationsystem.view.RegisterView;
import com.mycompany.airlinereservationsystem.view.AdminDashboardView;
import com.mycompany.airlinereservationsystem.view.PassengerDashboardView;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JOptionPane;

public class LoginController {
    private LoginModel model;
    private LoginView view;
    private boolean showPassword = false;
    
    public LoginController(LoginModel model, LoginView view) {
        this.model = model;
        this.view = view;
        
        
        // Login button
         view.loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = view.usernameField.getText();
                String password = new String(view.passwordField.getPassword());

                String role = model.validateCredentials(username, password);
                if (role != null) {
                    JOptionPane.showMessageDialog(view, "Login Successful as " + role);
                    
                    // Navigate to appropriate dashboard based on role
                    if (role.equals("admin")) {
                        navigateToAdminDashboard();
                    } else if (role.equals("passenger")) {
                        navigateToPassengerDashboard();
                    }

                } else {
                    JOptionPane.showMessageDialog(view, "Invalid username or password");
                }
            }
        });
        
        // Reset button
        view.resetButton.addActionListener(e -> {
            view.usernameField.setText("");
            view.passwordField.setText("");
        });
        
        // Show Button
        view.showButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPassword) {
                    view.passwordField.setEchoChar('*');
                    view.showButton.setBackground(Color.WHITE);
                    view.showButton.setForeground(new Color(28, 28, 28));
                } else {
                    view.passwordField.setEchoChar((char) 0);
                    view.showButton.setBackground(new Color(37, 159, 222));
                    view.showButton.setForeground(Color.WHITE);
                }
                showPassword = !showPassword;
            }
        });
        
        // Create an account button
        view.createButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                navigateRegisterView();
            }
        });
    }
    
    // Method for generating register window
    public void navigateRegisterView() {
        view.dispose();

        RegisterView register = new RegisterView();
        new RegisterController(register);
        register.setVisible(true);
    }

    // Method to navigate to admin dashboard
    private void navigateToAdminDashboard() {
        view.dispose();
        AdminDashboardView adminDashboard = new AdminDashboardView();
        new AdminDashboardController(adminDashboard);
        adminDashboard.setVisible(true);
    }

    // Method to navigate to passenger dashboard
    private void navigateToPassengerDashboard() {
        view.dispose();
        PassengerDashboardView passengerDashboard = new PassengerDashboardView();
        new PassengerDashboardController(passengerDashboard);
        passengerDashboard.setVisible(true);
    }
}
