package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.model.LoginModel;
import com.mycompany.airlinereservationsystem.view.AdminDashboardView;
import com.mycompany.airlinereservationsystem.view.AdminReportsView;
import com.mycompany.airlinereservationsystem.view.FlightManagementView;
import com.mycompany.airlinereservationsystem.view.LoginView;
import com.mycompany.airlinereservationsystem.view.SeatManagementView;

public class AdminDashboardController {

    private final AdminDashboardView view;

    public AdminDashboardController(AdminDashboardView view) {
        this.view = view;
        attachListeners();
    }

    private void attachListeners() {

        // Flight Management
        view.flightManagementButton.addActionListener(e -> {
            FlightManagementView fmv = new FlightManagementView();
            new FlightController(fmv);
            fmv.setVisible(true);
        });

        // Seat Management
        view.seatManagementButton.addActionListener(e -> {
            SeatManagementView smv = new SeatManagementView();
            new SeatManagementController(smv);
            smv.setVisible(true);
        });

        // Reports
        view.reportsButton.addActionListener(e -> {
            AdminReportsView arv = new AdminReportsView();
            new AdminReportsController(arv);
            arv.setVisible(true);
        });

        // Logout
        view.logoutButton.addActionListener(e -> logout());
    }

    private void logout() {
        view.dispose();
        LoginView loginView = new LoginView();
        new LoginController(new LoginModel("", ""), loginView);
        loginView.setVisible(true);
    }
}
