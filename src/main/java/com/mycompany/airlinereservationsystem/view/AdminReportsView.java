package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Admin reports screen with three tabs:
 *   1. Today's Flights (with occupancy)
 *   2. Revenue by Route
 *   3. Occupancy Report (all scheduled flights)
 *
 * Plus four KPI summary cards at the top.
 */
public class AdminReportsView extends JFrame {

    // ── KPI cards ─────────────────────────────────────────────────────────────
    public JLabel totalBookingsValue  = new JLabel("—");
    public JLabel totalRevenueValue   = new JLabel("—");
    public JLabel todayFlightsValue   = new JLabel("—");
    public JLabel totalPassengersValue= new JLabel("—");

    // ── Tab 1: Today's flights ─────────────────────────────────────────────
    public DefaultTableModel todayTableModel;
    public JTable            todayTable;

    // ── Tab 2: Revenue by route ────────────────────────────────────────────
    public DefaultTableModel revenueTableModel;
    public JTable            revenueTable;

    // ── Tab 3: Occupancy report ────────────────────────────────────────────
    public DefaultTableModel occupancyTableModel;
    public JTable            occupancyTable;

    // ── Toolbar ────────────────────────────────────────────────────────────
    public JButton refreshButton = new JButton("↺ Refresh");
    public JButton backButton    = new JButton("← Back");

    public AdminReportsView() {
        setTitle("AeroLink – Admin Reports");
        setSize(1050, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildTabs(),    BorderLayout.CENTER);
        add(buildFooter(),  BorderLayout.SOUTH);
    }

    // ── Header (title + KPI cards) ─────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(new Color(37, 159, 222));

        // Title bar
        JPanel titleBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        titleBar.setOpaque(false);
        JLabel title = new JLabel("Reports & Analytics");
        title.setFont(new Font("Roboto", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        titleBar.add(title);

        // KPI cards row
        JPanel cards = new JPanel(new GridLayout(1, 4, 12, 0));
        cards.setOpaque(false);
        cards.setBorder(BorderFactory.createEmptyBorder(0, 16, 12, 16));

        cards.add(kpiCard("Total Bookings",   totalBookingsValue,   "📋"));
        cards.add(kpiCard("Total Revenue",    totalRevenueValue,    "💰"));
        cards.add(kpiCard("Today's Flights",  todayFlightsValue,    "✈"));
        cards.add(kpiCard("Passengers",       totalPassengersValue, "👥"));

        outer.add(titleBar, BorderLayout.NORTH);
        outer.add(cards,    BorderLayout.CENTER);
        return outer;
    }

    private JPanel kpiCard(String label, JLabel valueLabel, String icon) {
        JPanel card = new JPanel(new GridLayout(3, 1, 0, 2));
        card.setBackground(new Color(255, 255, 255, 30));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255,255,255,80), 1, true),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        card.setOpaque(false);

        JLabel iconLbl = new JLabel(icon + "  " + label, SwingConstants.CENTER);
        iconLbl.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 12));
        iconLbl.setForeground(new Color(220, 240, 255));

        valueLabel.setFont(new Font("Roboto", Font.BOLD, 26));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(new JLabel()); // top spacer
        card.add(valueLabel);
        card.add(iconLbl);
        return card;
    }

    // ── Tabs ───────────────────────────────────────────────────────────────
    private JTabbedPane buildTabs() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Roboto", Font.BOLD, 13));

        tabs.addTab("✈  Today's Flights",   buildScrollTable(buildTodayTable()));
        tabs.addTab("💰  Revenue by Route",  buildScrollTable(buildRevenueTable()));
        tabs.addTab("📊  Occupancy",         buildScrollTable(buildOccupancyTable()));

        return tabs;
    }

    private JScrollPane buildScrollTable(JTable table) {
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        return scroll;
    }

    private JTable buildTodayTable() {
        String[] cols = {"Flight No.", "Origin", "Destination", "Departure", "Aircraft", "Status", "Booked/Total", "Occupancy"};
        todayTableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        todayTable = styledTable(todayTableModel);
        int[] w = {90, 160, 160, 130, 120, 90, 100, 90};
        applyWidths(todayTable, w);
        return todayTable;
    }

    private JTable buildRevenueTable() {
        String[] cols = {"Origin", "Destination", "Confirmed Bookings", "Total Revenue"};
        revenueTableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        revenueTable = styledTable(revenueTableModel);
        int[] w = {200, 200, 160, 160};
        applyWidths(revenueTable, w);
        return revenueTable;
    }

    private JTable buildOccupancyTable() {
        String[] cols = {"Flight No.", "Route", "Departure", "Booked", "Total", "Occupancy %"};
        occupancyTableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        occupancyTable = styledTable(occupancyTableModel);
        int[] w = {90, 240, 140, 70, 70, 100};
        applyWidths(occupancyTable, w);
        return occupancyTable;
    }

    private JTable styledTable(DefaultTableModel model) {
        JTable t = new JTable(model);
        t.setFont(new Font("Roboto", Font.PLAIN, 13));
        t.setRowHeight(28);
        t.getTableHeader().setFont(new Font("Roboto", Font.BOLD, 13));
        t.getTableHeader().setBackground(new Color(37, 159, 222));
        t.getTableHeader().setForeground(Color.WHITE);
        t.setSelectionBackground(new Color(200, 230, 255));
        t.setGridColor(new Color(220, 220, 220));
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        return t;
    }

    private void applyWidths(JTable t, int[] widths) {
        for (int i = 0; i < widths.length && i < t.getColumnCount(); i++)
            t.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
    }

    // ── Footer ─────────────────────────────────────────────────────────────
    private JPanel buildFooter() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        left.setOpaque(false);
        refreshButton.setBackground(new Color(37, 159, 222));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFont(new Font("Roboto", Font.BOLD, 13));
        refreshButton.setFocusPainted(false);
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.setPreferredSize(new Dimension(130, 36));
        left.add(refreshButton);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        right.setOpaque(false);
        backButton.setFont(new Font("Roboto", Font.PLAIN, 14));
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        right.add(backButton);

        panel.add(left,  BorderLayout.WEST);
        panel.add(right, BorderLayout.EAST);
        return panel;
    }
}
