package com.mycompany.airlinereservationsystem.controller;
import com.mycompany.airlinereservationsystem.model.LoginModel;
import com.mycompany.airlinereservationsystem.view.LoginView;
import com.mycompany.airlinereservationsystem.view.RegisterView;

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

                if (model.validateCredentials(username, password)) {
                    JOptionPane.showMessageDialog(view, "Login Successful");
                    
                    // Opening the main menu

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
                } else {
                    view.passwordField.setEchoChar((char) 0);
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
}
