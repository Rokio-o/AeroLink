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
    private final LoginModel model;
    private final LoginView  view;
    private boolean showPassword = false;

    public LoginController(LoginModel model, LoginView view) {
        this.model = model;
        this.view  = view;

        // ── Login button ──────────────────────────────────────────────────────
        view.loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String raw      = view.usernameField.getText();
                String username = raw.startsWith("  ") ? raw.substring(2).trim() : raw.trim();

                String rawPw   = new String(view.passwordField.getPassword());
                String password = rawPw.startsWith("  ") ? rawPw.substring(2) : rawPw;

                String role = model.validateCredentials(username, password);
                if (role != null) {
                    if (role.equals("admin")) {
                        navigateToAdminDashboard();
                    } else if (role.equals("passenger")) {
                        navigateToPassengerDashboard(model.getLastPassengerId(), username);
                    }
                } else {
                    JOptionPane.showMessageDialog(view, "Invalid username or password.",
                        "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ── Reset button ──────────────────────────────────────────────────────
        view.resetButton.addActionListener(e -> {
            view.usernameField.setText("");
            view.passwordField.setText("");
        });

        // ── Show/hide password ────────────────────────────────────────────────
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

        // ── Create an account link ────────────────────────────────────────────
        view.createButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                navigateRegisterView();
            }
        });
    }

    private void navigateRegisterView() {
        view.dispose();
        RegisterView register = new RegisterView();
        new RegisterController(register);
        register.setVisible(true);
    }

    private void navigateToAdminDashboard() {
        view.dispose();
        AdminDashboardView adminDashboard = new AdminDashboardView();
        new AdminDashboardController(adminDashboard);
        adminDashboard.setVisible(true);
    }

    private void navigateToPassengerDashboard(int passengerId, String username) {
        view.dispose();
        PassengerDashboardView passengerDashboard = new PassengerDashboardView();
        new PassengerDashboardController(passengerDashboard, passengerId, username);
        passengerDashboard.setVisible(true);
    }
}
