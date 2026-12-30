package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardView extends JFrame {

    public JLabel  titleLabel           = new JLabel("Admin Dashboard");
    public JButton flightManagementButton = new JButton("✈  Flight Management");
    public JButton seatManagementButton   = new JButton("💺  Seat Management");
    public JButton reportsButton          = new JButton("📊  Reports");
    public JButton logoutButton           = new JButton("⏻  Logout");

    public AdminDashboardView() {
        setTitle("AeroLink – Admin Dashboard");
        setSize(800, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(new Color(37, 159, 222));
        panel.setPreferredSize(new Dimension(0, 80));

        titleLabel.setFont(new Font("Roboto", Font.BOLD, 30));
        titleLabel.setForeground(Color.WHITE);
        panel.add(titleLabel);
        return panel;
    }

    private JPanel buildCenter() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(Color.WHITE);

        JPanel grid = new JPanel(new GridLayout(2, 2, 24, 24));
        grid.setBackground(Color.WHITE);
        grid.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        styleCard(flightManagementButton, new Color(37, 159, 222),  "Add, edit and manage flights");
        styleCard(seatManagementButton,   new Color(255, 140, 0),   "View and manage seat maps");
        styleCard(reportsButton,          new Color(60, 179, 113),  "Analytics, revenue and occupancy");
        styleCard(logoutButton,           new Color(180, 60, 60),   "Sign out of AeroLink");

        grid.add(flightManagementButton);
        grid.add(seatManagementButton);
        grid.add(reportsButton);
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
}
