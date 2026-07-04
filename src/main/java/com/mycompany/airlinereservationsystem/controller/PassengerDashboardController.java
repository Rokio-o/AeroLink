package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.view.PassengerDashboardView;
import com.mycompany.airlinereservationsystem.view.LoginView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PassengerDashboardController {
    private PassengerDashboardView view;

    public PassengerDashboardController(PassengerDashboardView view) {
        this.view = view;

        // Search Flights button
        view.searchFlightsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO: Navigate to Flight Search
                javax.swing.JOptionPane.showMessageDialog(view, "Flight Search - Coming Soon!");
            }
        });

        // My Bookings button
        view.myBookingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO: Navigate to My Bookings
                javax.swing.JOptionPane.showMessageDialog(view, "My Bookings - Coming Soon!");
            }
        });

        // Profile button
        view.profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO: Navigate to Profile
                javax.swing.JOptionPane.showMessageDialog(view, "My Profile - Coming Soon!");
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
