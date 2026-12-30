package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.view.LoginView;
import com.mycompany.airlinereservationsystem.view.RegisterView;
import com.mycompany.airlinereservationsystem.model.RegisterModel;
import com.mycompany.airlinereservationsystem.model.LoginModel;

import javax.swing.*;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterController {
    private RegisterView view;
    private boolean showPassword = false;
    private boolean showConfirmPassword = false;

    // Constructor
    public RegisterController(RegisterView view) {
        this.view = view;

        // Register Button
        view.registerButton.addActionListener(e -> {
            // Get user input
            String username = view.usernameTextField.getText().trim();
            String name = view.nameField.getText().trim();
            String ageStr = view.ageField.getText().trim();
            String month = (String) view.monthDropdown.getSelectedItem();
            String day = (String) view.dayDropdown.getSelectedItem();
            String year = (String) view.yearsDropdown.getSelectedItem();
            String gender = view.genderGroup.getSelection() != null ? view.genderGroup.getSelection().getActionCommand() : "";
            String address = view.addressTextArea.getText().trim();
            String contactStr = view.contactNumTextField.getText().trim();
            String email = view.emailTextField.getText().trim();
            String password = new String(view.passwordTextField.getPassword()).trim();
            String confirmPassword = new String(view.confirmPasswordTextField.getPassword()).trim();

            // Strip placeholder prefix if still present
            if (username.startsWith("  ")) username = username.substring(2).trim();
            if (name.startsWith("  ")) name = name.substring(2).trim();
            if (ageStr.startsWith("  ")) ageStr = ageStr.substring(2).trim();
            if (address.startsWith("  ")) address = address.substring(2).trim();
            if (contactStr.startsWith("  ")) contactStr = contactStr.substring(2).trim();
            if (email.startsWith("  ")) email = email.substring(2).trim();
            if (password.startsWith("  ")) password = password.substring(2).trim();
            if (confirmPassword.startsWith("  ")) confirmPassword = confirmPassword.substring(2).trim();

            // Validate username
            if (username.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Username is required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (username.contains(" ")) {
                JOptionPane.showMessageDialog(view, "Username cannot contain spaces.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!username.matches("^[a-zA-Z0-9_]+$")) {
                JOptionPane.showMessageDialog(view, "Username can only contain letters, numbers, and underscores.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check username uniqueness
            RegisterModel tempModel = new RegisterModel(username, "", "", "", "", "", 0, "");
            if (tempModel.isUsernameTaken(username)) {
                JOptionPane.showMessageDialog(view, "Username already exists. Please choose another.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validate password policy
            if (password.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Password is required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (password.length() < 8) {
                JOptionPane.showMessageDialog(view, "Password must be at least 8 characters long.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!password.matches(".*[A-Z].*")) {
                JOptionPane.showMessageDialog(view, "Password must contain at least one uppercase letter.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!password.matches(".*\\d.*")) {
                JOptionPane.showMessageDialog(view, "Password must contain at least one number.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) {
                JOptionPane.showMessageDialog(view, "Password must contain at least one special character.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validate confirm password
            if (confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please confirm your password.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(view, "Passwords do not match.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validate other required fields
            if (name.isEmpty() || ageStr.isEmpty() || gender.isEmpty() || address.isEmpty() ||
                contactStr.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(view, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!ageStr.matches("\\d+")) {
                JOptionPane.showMessageDialog(view, "Age must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!contactStr.matches("\\d+")) {
                JOptionPane.showMessageDialog(view, "Contact number must contain only numbers.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (contactStr.length() != 11) {
                JOptionPane.showMessageDialog(view, "Contact number must be exactly 11 digits.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(view, "Email must be valid (e.g., user@example.com).", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int age = Integer.parseInt(ageStr);
            String birthdate = year + "-" + String.format("%02d", getMonthNumber(month)) + "-" + String.format("%02d", Integer.parseInt(day));

            // Pass data to the model
            RegisterModel model = new RegisterModel(username, name, birthdate, gender, address, email, age, contactStr);
            boolean success = model.registerUser(password);

            if (success) {
                JOptionPane.showMessageDialog(view, "Registration Successful! Use your username to login.", "Success", JOptionPane.INFORMATION_MESSAGE);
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
                    view.showButton.setBackground(Color.WHITE);
                    view.showButton.setForeground(new Color(28, 28, 28));
                } else {
                    view.passwordTextField.setEchoChar((char) 0);
                    view.showButton.setBackground(new Color(37, 159, 222));
                    view.showButton.setForeground(Color.WHITE);
                }
                showPassword = !showPassword;
            }
        });

        // Show Confirm Password Button
        view.showConfirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (showConfirmPassword) {
                    view.confirmPasswordTextField.setEchoChar('*');
                    view.showConfirmButton.setBackground(Color.WHITE);
                    view.showConfirmButton.setForeground(new Color(28, 28, 28));
                } else {
                    view.confirmPasswordTextField.setEchoChar((char) 0);
                    view.showConfirmButton.setBackground(new Color(37, 159, 222));
                    view.showConfirmButton.setForeground(Color.WHITE);
                }
                showConfirmPassword = !showConfirmPassword;
            }
        });

        // Reset Button
        view.resetButton.addActionListener(e -> {
            view.usernameTextField.setText("");
            view.nameField.setText("");
            view.ageField.setText("");
            view.monthDropdown.setSelectedIndex(0);
            view.dayDropdown.setSelectedIndex(0);
            view.yearsDropdown.setSelectedIndex(0);
            view.genderGroup.clearSelection();
            view.addressTextArea.setText("");
            view.contactNumTextField.setText("");
            view.emailTextField.setText("");
            view.passwordTextField.setText("");
            view.confirmPasswordTextField.setText("");
        });

        // Back button
        view.backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                navigateLoginView();
            }
        });
    }

    private int getMonthNumber(String monthName) {
        String[] months = {"January","February","March","April","May","June",
                           "July","August","September","October","November","December"};
        for (int i = 0; i < months.length; i++) {
            if (months[i].equalsIgnoreCase(monthName)) return i + 1;
        }
        return 1;
    }

    private void navigateLoginView() {
        view.dispose();
        LoginView login = new LoginView();
        new LoginController(new LoginModel("", ""), login);
        login.setVisible(true);
    }
}
