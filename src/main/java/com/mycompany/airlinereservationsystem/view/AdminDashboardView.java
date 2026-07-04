package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardView extends JFrame {
    public JLabel titleLabel = new JLabel("Admin Dashboard");
    public JButton flightManagementButton = new JButton("Flight Management");
    public JButton seatManagementButton = new JButton("Seat Management");
    public JButton reportsButton = new JButton("Reports");
    public JButton logoutButton = new JButton("Logout");

    public AdminDashboardView() {
        setTitle("AeroLink - Admin Dashboard");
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
        styleButton(flightManagementButton);
        styleButton(seatManagementButton);
        styleButton(reportsButton);
        styleButton(logoutButton);

        contentPanel.add(flightManagementButton);
        contentPanel.add(seatManagementButton);
        contentPanel.add(reportsButton);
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
