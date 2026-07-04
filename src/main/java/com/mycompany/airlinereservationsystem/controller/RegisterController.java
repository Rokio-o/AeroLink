package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.view.LoginView;
import com.mycompany.airlinereservationsystem.view.RegisterView;
import com.mycompany.airlinereservationsystem.model.RegisterModel;
import com.mycompany.airlinereservationsystem.model.LoginModel;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterController {
    private RegisterView view;
    private boolean showPassword = false;

    // Constructor
    public RegisterController(RegisterView view) {
        this.view = view;

        // Register Button
        view.registerButton.addActionListener(e -> {
            // Get user input
            String name = view.nameField.getText().trim();
            String ageStr = view.ageField.getText().trim();
            String month = (String) view.monthDropdown.getSelectedItem();
            String day = (String) view.dayDropdown.getSelectedItem();
            String year = (String) view.yearsDropdown.getSelectedItem();
            String gender = view.genderGroup.getSelection() != null ? view.genderGroup.getSelection().getActionCommand() : "";
            String address = view.addressTextArea.getText().trim();
            String contactStr = view.contactNumTextField.getText().trim();
            String email = view.emailTextField.getText().trim();
            String username = view.usernameTextField.getText().trim();
            String password = view.passwordTextField.getText().trim();

            // Validate inputs
            if (name.isEmpty() || ageStr.isEmpty() || gender.isEmpty() || address.isEmpty() ||
                contactStr.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(view, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!ageStr.matches("\\d+")) {
                JOptionPane.showMessageDialog(view, "Age must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!contactStr.matches("09\\d+{9}")) {
                JOptionPane.showMessageDialog(view, "Contact number must be numeric.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!email.contains("@")) {
                JOptionPane.showMessageDialog(view, "Email must contain '@' symbol followed by its domain", "Error", JOptionPane.ERROR_MESSAGE);
            }

            int age = Integer.parseInt(ageStr);
            int contactNum = Integer.parseInt(contactStr);
            String birthdate = year + "-" + month + "-" + day;

            // Pass data to the model
            RegisterModel model = new RegisterModel(name, birthdate, gender, address, email, age, contactNum);
            boolean success = model.registerUser(username, password);

            if (success) {
                JOptionPane.showMessageDialog(view, "Registration Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                view.dispose();
                LoginView loginView = new LoginView();
                new LoginController(new LoginModel("", ""), loginView);
                loginView.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(view, "Registration failed. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Show Password Button
        view.showButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showPassword) {
                    view.passwordTextField.setEchoChar('*');
                } else {
                    view.passwordTextField.setEchoChar((char) 0);
                }
                showPassword = !showPassword;
            }
        });


        // Reset Button
        view.resetButton.addActionListener(e -> {
            view.nameField.setText("");
            view.ageField.setText("");
            view.monthDropdown.setSelectedIndex(0);
            view.dayDropdown.setSelectedIndex(0);
            view.yearsDropdown.setSelectedIndex(0);
            view.genderGroup.clearSelection();
            view.addressTextArea.setText("");
            view.contactNumTextField.setText("");
            view.emailTextField.setText("");
            view.usernameTextField.setText("");
            view.passwordTextField.setText("");
        });

        // Back button
        view.backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                navigateLoginView();
            }
        });
    }

    private void navigateLoginView() {
        view.dispose();
        LoginView login = new LoginView();
        new LoginController(new LoginModel("", ""), login);
        login.setVisible(true);
    }
}
