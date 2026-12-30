package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * Boarding-pass / ticket display shown after successful payment.
 */
public class TicketView extends JFrame {

    public JButton closeButton     = new JButton("Close");
    public JButton backToDashboard = new JButton("Back to Dashboard");

    // All populated by the controller via setTicketData()
    private JLabel pnrValue        = new JLabel();
    private JLabel passengerValue  = new JLabel();
    private JLabel flightValue     = new JLabel();
    private JLabel fromValue       = new JLabel();
    private JLabel toValue         = new JLabel();
    private JLabel departureValue  = new JLabel();
    private JLabel arrivalValue    = new JLabel();
    private JLabel seatValue       = new JLabel();
    private JLabel classValue      = new JLabel();
    private JLabel fareValue       = new JLabel();
    private JLabel methodValue     = new JLabel();
    private JLabel statusValue     = new JLabel();

    public TicketView() {
        setTitle("AeroLink – Booking Confirmation");
        setSize(560, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(240, 245, 255));

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildTicket(),  BorderLayout.CENTER);
        add(buildFooter(),  BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(new Color(37, 159, 222));
        panel.setPreferredSize(new Dimension(0, 65));

        JLabel icon = new JLabel("✈  Booking Confirmed!");
        icon.setFont(new Font("Segoe UI Symbol", Font.BOLD, 24));
        icon.setForeground(Color.WHITE);
        panel.add(icon);
        return panel;
    }

    private JScrollPane buildTicket() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(20, 30, 20, 30),
            BorderFactory.createCompoundBorder(
                new LineBorder(new Color(37, 159, 222), 2, true),
                BorderFactory.createEmptyBorder(20, 24, 20, 24)
            )
        ));

        // PNR hero display
        JLabel pnrTitle = new JLabel("PNR", SwingConstants.CENTER);
        pnrTitle.setFont(new Font("Roboto", Font.PLAIN, 13));
        pnrTitle.setForeground(Color.GRAY);
        pnrTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        pnrValue.setFont(new Font("Roboto", Font.BOLD, 42));
        pnrValue.setForeground(new Color(37, 159, 222));
        pnrValue.setAlignmentX(Component.CENTER_ALIGNMENT);

        statusValue.setFont(new Font("Roboto", Font.BOLD, 15));
        statusValue.setForeground(new Color(0, 160, 60));
        statusValue.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(pnrTitle);
        card.add(pnrValue);
        card.add(Box.createVerticalStrut(4));
        card.add(statusValue);
        card.add(Box.createVerticalStrut(16));
        card.add(makeSeparator());
        card.add(Box.createVerticalStrut(14));

        // Flight route row
        JPanel routePanel = new JPanel(new GridLayout(1, 3));
        routePanel.setOpaque(false);
        routePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        JPanel fromPanel = makeRouteStop("FROM", fromValue);
        JPanel arrowPanel = new JPanel(new GridBagLayout());
        arrowPanel.setOpaque(false);
        JLabel arrow = new JLabel("✈", SwingConstants.CENTER);
        arrow.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 28));
        arrow.setForeground(new Color(37, 159, 222));
        arrowPanel.add(arrow);
        JPanel toPanel = makeRouteStop("TO", toValue);

        routePanel.add(fromPanel);
        routePanel.add(arrowPanel);
        routePanel.add(toPanel);
        card.add(routePanel);
        card.add(Box.createVerticalStrut(14));
        card.add(makeSeparator());
        card.add(Box.createVerticalStrut(14));

        // Detail rows
        Font labelFont = new Font("Roboto", Font.BOLD, 13);
        Font valueFont = new Font("Roboto", Font.PLAIN, 14);
        Color gray = new Color(90, 90, 90);

        JComponent[][] rows = {
            {makeLabel("Passenger",   labelFont, gray), passengerValue},
            {makeLabel("Flight No.",  labelFont, gray), flightValue},
            {makeLabel("Departure",   labelFont, gray), departureValue},
            {makeLabel("Arrival",     labelFont, gray), arrivalValue},
            {makeLabel("Seat",        labelFont, gray), seatValue},
            {makeLabel("Class",       labelFont, gray), classValue},
            {makeLabel("Total Fare",  labelFont, gray), fareValue},
            {makeLabel("Payment",     labelFont, gray), methodValue},
        };

        for (JComponent[] row : rows) {
            row[1].setFont(valueFont);
            card.add(makeDetailRow((JLabel) row[0], row[1]));
            card.add(Box.createVerticalStrut(6));
        }

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(new Color(240, 245, 255));
        wrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        wrapper.add(card, BorderLayout.CENTER);

        return new JScrollPane(wrapper,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    }

    private JPanel makeRouteStop(String label, JLabel valueLabel) {
        JPanel p = new JPanel(new GridLayout(2, 1));
        p.setOpaque(false);
        JLabel lbl = new JLabel(label, SwingConstants.CENTER);
        lbl.setFont(new Font("Roboto", Font.PLAIN, 11));
        lbl.setForeground(Color.GRAY);
        valueLabel.setFont(new Font("Roboto", Font.BOLD, 18));
        valueLabel.setForeground(new Color(28, 28, 28));
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        p.add(lbl);
        p.add(valueLabel);
        return p;
    }

    private JPanel makeDetailRow(JLabel label, JComponent value) {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        row.add(label, BorderLayout.WEST);
        row.add(value, BorderLayout.CENTER);
        return row;
    }

    private JLabel makeLabel(String text, Font font, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        lbl.setForeground(color);
        lbl.setPreferredSize(new Dimension(110, 24));
        return lbl;
    }

    private JSeparator makeSeparator() {
        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setForeground(new Color(220, 220, 220));
        return sep;
    }

    private JPanel buildFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 12));
        panel.setBackground(new Color(240, 245, 255));
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 215, 240)));

        closeButton.setFont(new Font("Roboto", Font.PLAIN, 14));
        closeButton.setFocusPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.setPreferredSize(new Dimension(120, 38));

        backToDashboard.setBackground(new Color(37, 159, 222));
        backToDashboard.setForeground(Color.WHITE);
        backToDashboard.setFont(new Font("Roboto", Font.BOLD, 14));
        backToDashboard.setFocusPainted(false);
        backToDashboard.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backToDashboard.setPreferredSize(new Dimension(200, 38));
        backToDashboard.addActionListener(e -> dispose());

        panel.add(closeButton);
        panel.add(backToDashboard);
        return panel;
    }

    /**
     * Populates every field on the ticket.
     * Called by PaymentController after successful payment.
     */
    public void setTicketData(String pnr, String passengerName, String flightNo,
                              String from, String to, String departure, String arrival,
                              String seat, String seatClass, double fare,
                              String paymentMethod, String status) {
        pnrValue.setText(pnr);
        passengerValue.setText(passengerName);
        flightValue.setText(flightNo);
        fromValue.setText(from);
        toValue.setText(to);
        departureValue.setText(departure);
        arrivalValue.setText(arrival);
        seatValue.setText(seat);
        classValue.setText(seatClass);
        fareValue.setText(String.format("₱ %.2f", fare));
        fareValue.setForeground(new Color(37, 159, 222));
        methodValue.setText(paymentMethod);
        statusValue.setText("● " + status);
    }
}
