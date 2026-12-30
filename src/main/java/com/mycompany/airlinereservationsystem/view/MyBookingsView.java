package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Shows a passenger's booking history with the ability to view the ticket
 * or cancel a Pending/Confirmed booking.
 */
public class MyBookingsView extends JFrame {

    public JTable            bookingTable;
    public DefaultTableModel tableModel;

    public JButton viewTicketButton  = new JButton("🎫 View Ticket");
    public JButton cancelBkButton    = new JButton("✕ Cancel Booking");
    public JButton refreshButton     = new JButton("↺ Refresh");
    public JButton backButton        = new JButton("← Back");

    // Status filter
    public JComboBox<String> statusFilter = new JComboBox<>(
        new String[]{"All", "Confirmed", "Pending", "Cancelled"});

    private static final String[] COLUMNS = {
        "ID", "PNR", "Flight", "Route", "Departure", "Seat", "Class", "Fare (₱)", "Status", "Booked On"
    };

    public MyBookingsView() {
        setTitle("AeroLink – My Bookings");
        setSize(1050, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildCenter(),  BorderLayout.CENTER);
        add(buildFooter(),  BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(37, 159, 222));
        panel.setPreferredSize(new Dimension(0, 60));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        JLabel title = new JLabel("My Bookings");
        title.setFont(new Font("Roboto", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        filterPanel.setOpaque(false);
        JLabel filterLbl = new JLabel("Status:");
        filterLbl.setFont(new Font("Roboto", Font.BOLD, 13));
        filterLbl.setForeground(Color.WHITE);
        statusFilter.setFont(new Font("Roboto", Font.PLAIN, 13));
        statusFilter.setPreferredSize(new Dimension(130, 32));
        filterPanel.add(filterLbl);
        filterPanel.add(statusFilter);

        panel.add(title,       BorderLayout.WEST);
        panel.add(filterPanel, BorderLayout.EAST);
        return panel;
    }

    private JScrollPane buildCenter() {
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        bookingTable = new JTable(tableModel);
        bookingTable.setFont(new Font("Roboto", Font.PLAIN, 13));
        bookingTable.setRowHeight(28);
        bookingTable.getTableHeader().setFont(new Font("Roboto", Font.BOLD, 13));
        bookingTable.getTableHeader().setBackground(new Color(37, 159, 222));
        bookingTable.getTableHeader().setForeground(Color.WHITE);
        bookingTable.setSelectionBackground(new Color(200, 230, 255));
        bookingTable.setGridColor(new Color(220, 220, 220));
        bookingTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Hide internal booking_id column
        bookingTable.getColumnModel().getColumn(0).setMinWidth(0);
        bookingTable.getColumnModel().getColumn(0).setMaxWidth(0);
        bookingTable.getColumnModel().getColumn(0).setWidth(0);

        int[] widths = {0, 80, 90, 190, 130, 60, 80, 90, 90, 130};
        for (int i = 1; i < widths.length; i++)
            bookingTable.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);

        JScrollPane scroll = new JScrollPane(bookingTable);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        return scroll;
    }

    private JPanel buildFooter() {
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        left.setOpaque(false);

        style(viewTicketButton,  new Color(37, 159, 222), Color.WHITE);
        style(cancelBkButton,    new Color(220, 53, 69),  Color.WHITE);
        style(refreshButton,     new Color(108,117,125),  Color.WHITE);

        backButton.setFont(new Font("Roboto", Font.PLAIN, 14));
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        left.add(viewTicketButton);
        left.add(cancelBkButton);
        left.add(refreshButton);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        right.setOpaque(false);
        right.add(backButton);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)));
        panel.add(left,  BorderLayout.WEST);
        panel.add(right, BorderLayout.EAST);
        return panel;
    }

    private void style(JButton btn, Color bg, Color fg) {
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("Roboto", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(160, 36));
    }
}
