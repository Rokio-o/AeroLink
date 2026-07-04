package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import java.awt.*;

public class PassengerDashboardView extends JFrame {
    public JLabel titleLabel = new JLabel("Passenger Dashboard");
    public JButton searchFlightsButton = new JButton("Search Flights");
    public JButton myBookingsButton = new JButton("My Bookings");
    public JButton profileButton = new JButton("My Profile");
    public JButton logoutButton = new JButton("Logout");

    public PassengerDashboardView() {
        setTitle("AeroLink - Passenger Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(37, 159, 222));

        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(37, 159, 222));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));

        titleLabel.setFont(new Font("Roboto", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        // Main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setLayout(new GridLayout(4, 1, 20, 20));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));

        // Style buttons
        styleButton(searchFlightsButton);
        styleButton(myBookingsButton);
        styleButton(profileButton);
        styleButton(logoutButton);

        contentPanel.add(searchFlightsButton);
        contentPanel.add(myBookingsButton);
        contentPanel.add(profileButton);
        contentPanel.add(logoutButton);

        add(headerPanel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Roboto", Font.BOLD, 16));
        button.setBackground(new Color(37, 159, 222));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
