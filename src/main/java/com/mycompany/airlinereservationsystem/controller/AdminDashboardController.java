package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.view.AdminDashboardView;
import com.mycompany.airlinereservationsystem.view.LoginView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminDashboardController {
    private AdminDashboardView view;

    public AdminDashboardController(AdminDashboardView view) {
        this.view = view;

        // Flight Management button
        view.flightManagementButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO: Navigate to Flight Management
                javax.swing.JOptionPane.showMessageDialog(view, "Flight Management - Coming Soon!");
            }
        });

        // Seat Management button
        view.seatManagementButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO: Navigate to Seat Management
                javax.swing.JOptionPane.showMessageDialog(view, "Seat Management - Coming Soon!");
            }
        });

        // Reports button
        view.reportsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO: Navigate to Reports
                javax.swing.JOptionPane.showMessageDialog(view, "Reports - Coming Soon!");
            }
        });

        // Logout button
        view.logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logout();
            }
        });
    }

    private void logout() {
        view.dispose();
        LoginView loginView = new LoginView();
        new LoginController(new com.mycompany.airlinereservationsystem.model.LoginModel("", ""), loginView);
        loginView.setVisible(true);
    }
}
