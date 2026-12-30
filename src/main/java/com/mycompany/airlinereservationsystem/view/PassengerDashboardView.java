package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import java.awt.*;

public class PassengerDashboardView extends JFrame {

    public JLabel  titleLabel        = new JLabel("Passenger Dashboard");
    public JLabel  welcomeLabel      = new JLabel("");
    public JButton searchFlightsButton = new JButton("🔍 Search Flights");
    public JButton myBookingsButton  = new JButton("📋 My Bookings");
    public JButton profileButton     = new JButton("👤 My Profile");
    public JButton logoutButton      = new JButton("⏻ Logout");

    public PassengerDashboardView() {
        setTitle("AeroLink – Passenger Dashboard");
        setSize(800, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(37, 159, 222));
        panel.setPreferredSize(new Dimension(0, 80));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));

        titleLabel.setFont(new Font("Roboto", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);

        welcomeLabel.setFont(new Font("Roboto", Font.PLAIN, 15));
        welcomeLabel.setForeground(new Color(220, 240, 255));

        JPanel left = new JPanel(new GridLayout(2, 1));
        left.setOpaque(false);
        left.add(titleLabel);
        left.add(welcomeLabel);

        panel.add(left, BorderLayout.WEST);
        return panel;
    }

    private JPanel buildCenter() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(Color.WHITE);

        JPanel grid = new JPanel(new GridLayout(2, 2, 24, 24));
        grid.setBackground(Color.WHITE);
        grid.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        styleCard(searchFlightsButton, new Color(37, 159, 222),  "Search for available flights");
        styleCard(myBookingsButton,    new Color(255, 140, 0),    "View and manage your bookings");
        styleCard(profileButton,       new Color(60, 179, 113),   "View and edit your profile");
        styleCard(logoutButton,        new Color(180, 60, 60),    "Sign out of AeroLink");

        grid.add(searchFlightsButton);
        grid.add(myBookingsButton);
        grid.add(profileButton);
        grid.add(logoutButton);

        wrapper.add(grid);
        return wrapper;
    }

    private void styleCard(JButton btn, Color bg, String tooltip) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Roboto", Font.BOLD, 18));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setToolTipText(tooltip);
        btn.setPreferredSize(new Dimension(240, 110));
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(bg.darker(), 1, true),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
    }

    /** Called by the controller to show the logged-in user's name. */
    public void setWelcomeText(String username) {
        welcomeLabel.setText("Welcome, " + username + "  👋");
    }
}
