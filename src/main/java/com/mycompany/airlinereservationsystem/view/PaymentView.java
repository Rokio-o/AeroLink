package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import java.awt.*;

/**
 * Simulated payment screen.
 * Shows booking summary and lets the passenger choose a payment method.
 */
public class PaymentView extends JFrame {

    // ── Summary labels (populated by controller) ──────────────────────────────
    public JLabel pnrLabel         = new JLabel("-");
    public JLabel flightLabel      = new JLabel("-");
    public JLabel routeLabel       = new JLabel("-");
    public JLabel departureLabel   = new JLabel("-");
    public JLabel seatLabel        = new JLabel("-");
    public JLabel fareLabel        = new JLabel("-");

    // ── Payment method ────────────────────────────────────────────────────────
    public JComboBox<String> methodCombo = new JComboBox<>(
        new String[]{"Credit Card", "Debit Card", "GCash", "Cash"});

    // ── Action buttons ────────────────────────────────────────────────────────
    public JButton payButton    = new JButton("Pay Now");
    public JButton cancelButton = new JButton("Cancel Booking");

    public PaymentView() {
        setTitle("AeroLink – Payment");
        setSize(520, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(Color.WHITE);

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildCenter(),  BorderLayout.CENTER);
        add(buildFooter(),  BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(new Color(37, 159, 222));
        panel.setPreferredSize(new Dimension(0, 60));
        JLabel title = new JLabel("Complete Your Payment");
        title.setFont(new Font("Roboto", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        panel.add(title);
        return panel;
    }

    private JPanel buildCenter() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 10, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont  = new Font("Roboto", Font.BOLD, 14);
        Font valueFont  = new Font("Roboto", Font.PLAIN, 14);
        Color labelColor = new Color(80, 80, 80);

        // Booking details rows
        String[] lblTexts = {"PNR:", "Flight:", "Route:", "Departure:", "Seat:", "Total Fare:"};
        JLabel[] values   = {pnrLabel, flightLabel, routeLabel, departureLabel, seatLabel, fareLabel};

        for (int i = 0; i < lblTexts.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.weightx = 0.3;
            JLabel lbl = new JLabel(lblTexts[i]);
            lbl.setFont(labelFont);
            lbl.setForeground(labelColor);
            panel.add(lbl, gbc);

            gbc.gridx = 1; gbc.weightx = 0.7;
            values[i].setFont(valueFont);
            panel.add(values[i], gbc);
        }

        // Separator
        gbc.gridx = 0; gbc.gridy = lblTexts.length;
        gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(14, 4, 14, 4);
        JSeparator sep = new JSeparator();
        panel.add(sep, gbc);

        // Payment method row
        gbc.gridy++;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0; gbc.weightx = 0.3;
        JLabel methodLbl = new JLabel("Payment Method:");
        methodLbl.setFont(labelFont);
        methodLbl.setForeground(labelColor);
        panel.add(methodLbl, gbc);

        gbc.gridx = 1; gbc.weightx = 0.7;
        methodCombo.setFont(valueFont);
        methodCombo.setPreferredSize(new Dimension(200, 32));
        panel.add(methodCombo, gbc);

        return panel;
    }

    private JPanel buildFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 14));
        panel.setBackground(new Color(248, 248, 248));
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)));

        payButton.setBackground(new Color(37, 159, 222));
        payButton.setForeground(Color.WHITE);
        payButton.setFont(new Font("Roboto", Font.BOLD, 15));
        payButton.setFocusPainted(false);
        payButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        payButton.setPreferredSize(new Dimension(160, 42));

        cancelButton.setBackground(new Color(220, 53, 69));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Roboto", Font.BOLD, 15));
        cancelButton.setFocusPainted(false);
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.setPreferredSize(new Dimension(180, 42));

        panel.add(cancelButton);
        panel.add(payButton);
        return panel;
    }

    /** Populates the summary section. Called by the controller. */
    public void setBookingSummary(String pnr, String flight, String route,
                                  String departure, String seat, double fare) {
        pnrLabel.setText(pnr);
        flightLabel.setText(flight);
        routeLabel.setText(route);
        departureLabel.setText(departure);
        seatLabel.setText(seat);
        fareLabel.setText(String.format("₱ %.2f", fare));
        fareLabel.setForeground(new Color(37, 159, 222));
        fareLabel.setFont(new Font("Roboto", Font.BOLD, 16));
    }
}
