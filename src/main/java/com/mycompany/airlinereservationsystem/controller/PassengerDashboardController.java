package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.model.LoginModel;
import com.mycompany.airlinereservationsystem.view.FlightSearchView;
import com.mycompany.airlinereservationsystem.view.MyBookingsView;
import com.mycompany.airlinereservationsystem.view.PassengerDashboardView;
import com.mycompany.airlinereservationsystem.view.PassengerProfileView;
import com.mycompany.airlinereservationsystem.view.LoginView;

import java.awt.event.ActionListener;

public class PassengerDashboardController {

    private final PassengerDashboardView view;
    private final int    passengerId;
    private final String username;

    /** Primary constructor — always use this after a successful login. */
    public PassengerDashboardController(PassengerDashboardView view,
                                        int passengerId, String username) {
        this.view        = view;
        this.passengerId = passengerId;
        this.username    = username;

        view.setWelcomeText(username);
        attachListeners();
    }

    private void attachListeners() {

        // Search Flights
        view.searchFlightsButton.addActionListener(e -> openFlightSearch());

        // My Bookings
        view.myBookingsButton.addActionListener(e -> openMyBookings());

        // My Profile
        view.profileButton.addActionListener(e -> openProfile());

        // Logout
        view.logoutButton.addActionListener(e -> logout());
    }

    private void openFlightSearch() {
        FlightSearchView searchView = new FlightSearchView();
        new FlightSearchController(searchView, passengerId, username);
        searchView.setVisible(true);
    }

    private void openMyBookings() {
        MyBookingsView bookingsView = new MyBookingsView();
        new MyBookingsController(bookingsView, passengerId, username);
        bookingsView.setVisible(true);
    }

    private void openProfile() {
        PassengerProfileView profileView = new PassengerProfileView();
        new PassengerProfileController(profileView, passengerId);
        profileView.setVisible(true);
    }

    private void logout() {
        view.dispose();
        LoginView loginView = new LoginView();
        new LoginController(new LoginModel("", ""), loginView);
        loginView.setVisible(true);
    }
}
