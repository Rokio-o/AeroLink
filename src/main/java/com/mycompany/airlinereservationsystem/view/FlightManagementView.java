package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FlightManagementView extends JFrame {

    // ── Toolbar buttons ───────────────────────────────────────────────────────
    public JButton addButton    = new JButton("+ Add Flight");
    public JButton editButton   = new JButton("✎ Edit");
    public JButton deleteButton = new JButton("✕ Delete");
    public JButton refreshButton= new JButton("↺ Refresh");
    public JButton backButton   = new JButton("← Back");

    // ── Search bar ────────────────────────────────────────────────────────────
    public JTextField searchField = new JTextField();
    public JButton    searchButton = new JButton("Search");

    // ── Table ─────────────────────────────────────────────────────────────────
    public JTable flightTable;
    public DefaultTableModel tableModel;

    private static final String[] COLUMNS = {
        "ID", "Flight No.", "Origin", "Destination",
        "Departure", "Arrival", "Aircraft", "Status", "Base Fare (₱)"
    };

    public FlightManagementView() {
        setTitle("AeroLink – Flight Management");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildCenter(),  BorderLayout.CENTER);
        add(buildToolbar(), BorderLayout.SOUTH);
    }

    // ── Header ────────────────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(37, 159, 222));
        panel.setPreferredSize(new Dimension(0, 60));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        JLabel title = new JLabel("Flight Management");
        title.setFont(new Font("Roboto", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        // Search on the right
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 12));
        searchPanel.setOpaque(false);
        searchField.setPreferredSize(new Dimension(220, 34));
        searchField.setFont(new Font("Roboto", Font.PLAIN, 14));
        searchField.setToolTipText("Filter by flight number, origin or destination");
        styleHeaderButton(searchButton);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        panel.add(title,       BorderLayout.WEST);
        panel.add(searchPanel, BorderLayout.EAST);
        return panel;
    }

    // ── Table ─────────────────────────────────────────────────────────────────
    private JScrollPane buildCenter() {
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        flightTable = new JTable(tableModel);
        flightTable.setFont(new Font("Roboto", Font.PLAIN, 14));
        flightTable.setRowHeight(28);
        flightTable.getTableHeader().setFont(new Font("Roboto", Font.BOLD, 14));
        flightTable.getTableHeader().setBackground(new Color(37, 159, 222));
        flightTable.getTableHeader().setForeground(Color.WHITE);
        flightTable.setSelectionBackground(new Color(200, 230, 255));
        flightTable.setGridColor(new Color(220, 220, 220));
        flightTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Column widths
        int[] widths = {40, 100, 160, 160, 140, 140, 120, 90, 110};
        for (int i = 0; i < widths.length; i++)
            flightTable.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);

        JScrollPane scroll = new JScrollPane(flightTable);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        return scroll;
    }

    // ── Bottom toolbar ────────────────────────────────────────────────────────
    private JPanel buildToolbar() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)));

        styleButton(addButton,    new Color(37, 159, 222), Color.WHITE);
        styleButton(editButton,   new Color(255, 165, 0),  Color.WHITE);
        styleButton(deleteButton, new Color(220, 53, 69),  Color.WHITE);
        styleButton(refreshButton,new Color(108, 117, 125),Color.WHITE);

        // Back button on the right
        backButton.setFont(new Font("Roboto", Font.PLAIN, 14));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setFocusPainted(false);

        panel.add(addButton);
        panel.add(editButton);
        panel.add(deleteButton);
        panel.add(refreshButton);

        // Push back to right
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        right.setOpaque(false);
        right.add(backButton);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(new Color(245, 245, 245));
        wrapper.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)));
        wrapper.add(panel, BorderLayout.WEST);
        wrapper.add(right, BorderLayout.EAST);
        return wrapper;
    }

    private void styleButton(JButton btn, Color bg, Color fg) {
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("Roboto", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(130, 36));
    }

    private void styleHeaderButton(JButton btn) {
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(37, 159, 222));
        btn.setFont(new Font("Roboto", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
    }

    // ── Flight dialog (Add / Edit) ────────────────────────────────────────────

    public static final String[] STATUS_OPTIONS =
        {"Scheduled", "Delayed", "Cancelled", "Departed", "Arrived"};

    public JTextField  dlgFlightNo    = new JTextField();
    public JTextField  dlgOrigin      = new JTextField();
    public JTextField  dlgDestination = new JTextField();
    public JTextField  dlgDeparture   = new JTextField();   // "yyyy-MM-dd HH:mm"
    public JTextField  dlgArrival     = new JTextField();
    public JComboBox<String> dlgAircraft = new JComboBox<>();
    public JComboBox<String> dlgStatus   = new JComboBox<>(STATUS_OPTIONS);
    public JTextField  dlgBaseFare    = new JTextField();

    /**
     * Builds and returns a reusable modal dialog for Add/Edit.
     * The caller populates dlgXxx fields before calling setVisible(true).
     */
    public JDialog buildFlightDialog(String title) {
        JDialog dlg = new JDialog(this, title, true);
        dlg.setSize(500, 450);
        dlg.setLocationRelativeTo(this);
        dlg.setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(9, 2, 8, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        String[] labels = {
            "Flight Number:", "Origin:", "Destination:",
            "Departure (yyyy-MM-dd HH:mm):", "Arrival (yyyy-MM-dd HH:mm):",
            "Aircraft:", "Status:", "Base Fare (₱):"
        };
        JComponent[] fields = {
            dlgFlightNo, dlgOrigin, dlgDestination,
            dlgDeparture, dlgArrival,
            dlgAircraft, dlgStatus, dlgBaseFare
        };

        Font labelFont = new Font("Roboto", Font.BOLD, 13);
        Font fieldFont = new Font("Roboto", Font.PLAIN, 13);
        for (int i = 0; i < labels.length; i++) {
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(labelFont);
            form.add(lbl);
            fields[i].setFont(fieldFont);
            form.add(fields[i]);
        }

        // Buttons row
        JButton saveBtn   = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        saveBtn.setName("saveBtn");
        saveBtn.setBackground(new Color(37, 159, 222));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Roboto", Font.BOLD, 14));
        saveBtn.setFocusPainted(false);
        cancelBtn.setFont(new Font("Roboto", Font.PLAIN, 14));
        cancelBtn.addActionListener(ev -> dlg.dispose());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        btnPanel.add(cancelBtn);
        btnPanel.add(saveBtn);

        dlg.add(form,     BorderLayout.CENTER);
        dlg.add(btnPanel, BorderLayout.SOUTH);
        return dlg;
    }
}
