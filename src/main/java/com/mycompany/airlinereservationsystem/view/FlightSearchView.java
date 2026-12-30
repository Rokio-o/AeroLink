package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Passenger flight search screen.
 * Shows a search bar (origin / destination / date) and a results table.
 */
public class FlightSearchView extends JFrame {

    // ── Search bar inputs ─────────────────────────────────────────────────────
    public JTextField originField      = new JTextField();
    public JTextField destinationField = new JTextField();
    public JTextField dateField        = new JTextField();   // yyyy-MM-dd
    public JButton    searchButton     = new JButton("Search");
    public JButton    clearButton      = new JButton("Clear");

    // ── Results table ─────────────────────────────────────────────────────────
    public JTable            flightTable;
    public DefaultTableModel tableModel;

    private static final String[] COLUMNS = {
        "ID", "Flight No.", "Origin", "Destination",
        "Departure", "Arrival", "Aircraft", "Status", "Fare (₱)", "Seats Left"
    };

    // ── Action buttons ────────────────────────────────────────────────────────
    public JButton bookButton = new JButton("Book Selected Flight");
    public JButton backButton = new JButton("← Back");

    public FlightSearchView() {
        setTitle("AeroLink – Search Flights");
        setSize(1050, 640);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildCenter(),  BorderLayout.CENTER);
        add(buildFooter(),  BorderLayout.SOUTH);
    }

    // ── Header (search bar) ───────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(new Color(37, 159, 222));
        outer.setPreferredSize(new Dimension(0, 110));

        JLabel title = new JLabel("Search Available Flights");
        title.setFont(new Font("Roboto", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(10, 20, 4, 0));

        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        searchBar.setOpaque(false);

        Font labelFont = new Font("Roboto", Font.BOLD, 13);
        Font fieldFont = new Font("Roboto", Font.PLAIN, 13);

        originField.setPreferredSize(new Dimension(170, 34));
        originField.setFont(fieldFont);
        originField.setToolTipText("e.g. Manila");

        destinationField.setPreferredSize(new Dimension(170, 34));
        destinationField.setFont(fieldFont);
        destinationField.setToolTipText("e.g. Cebu");

        dateField.setPreferredSize(new Dimension(120, 34));
        dateField.setFont(fieldFont);
        dateField.setToolTipText("yyyy-MM-dd  (leave blank for all dates)");

        styleHeaderBtn(searchButton, new Color(255, 255, 255), new Color(37, 159, 222));
        styleHeaderBtn(clearButton,  new Color(200, 200, 200), Color.DARK_GRAY);

        searchBar.add(label("From:", labelFont));
        searchBar.add(originField);
        searchBar.add(label("To:", labelFont));
        searchBar.add(destinationField);
        searchBar.add(label("Date:", labelFont));
        searchBar.add(dateField);
        searchBar.add(searchButton);
        searchBar.add(clearButton);

        outer.add(title,     BorderLayout.NORTH);
        outer.add(searchBar, BorderLayout.CENTER);
        return outer;
    }

    private JLabel label(String text, Font font) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(font);
        lbl.setForeground(Color.WHITE);
        return lbl;
    }

    // ── Results table ─────────────────────────────────────────────────────────
    private JScrollPane buildCenter() {
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        flightTable = new JTable(tableModel);
        flightTable.setFont(new Font("Roboto", Font.PLAIN, 13));
        flightTable.setRowHeight(28);
        flightTable.getTableHeader().setFont(new Font("Roboto", Font.BOLD, 13));
        flightTable.getTableHeader().setBackground(new Color(37, 159, 222));
        flightTable.getTableHeader().setForeground(Color.WHITE);
        flightTable.setSelectionBackground(new Color(200, 230, 255));
        flightTable.setGridColor(new Color(220, 220, 220));
        flightTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Hide the internal flight_id column (index 0) — used only by controller
        flightTable.getColumnModel().getColumn(0).setMinWidth(0);
        flightTable.getColumnModel().getColumn(0).setMaxWidth(0);
        flightTable.getColumnModel().getColumn(0).setWidth(0);

        int[] widths = {0, 90, 150, 150, 135, 135, 110, 90, 90, 90};
        for (int i = 1; i < widths.length; i++)
            flightTable.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);

        JScrollPane scroll = new JScrollPane(flightTable);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        return scroll;
    }

    // ── Footer ────────────────────────────────────────────────────────────────
    private JPanel buildFooter() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        panel.setBackground(new Color(248, 248, 248));

        bookButton.setBackground(new Color(37, 159, 222));
        bookButton.setForeground(Color.WHITE);
        bookButton.setFont(new Font("Roboto", Font.BOLD, 15));
        bookButton.setFocusPainted(false);
        bookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bookButton.setPreferredSize(new Dimension(220, 40));

        backButton.setFont(new Font("Roboto", Font.PLAIN, 14));
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setPreferredSize(new Dimension(110, 40));

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        right.setOpaque(false);
        right.add(backButton);
        right.add(bookButton);

        panel.add(right, BorderLayout.EAST);
        return panel;
    }

    private void styleHeaderBtn(JButton btn, Color bg, Color fg) {
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("Roboto", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(100, 34));
    }
}
