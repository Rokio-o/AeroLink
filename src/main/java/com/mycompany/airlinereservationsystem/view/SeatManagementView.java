package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Admin seat management screen.
 * Shows a dropdown of all flights; selecting one loads its seat map into a table.
 * Admin can manually release a seat (e.g. for a cancelled booking already handled outside the system).
 */
public class SeatManagementView extends JFrame {

    public JComboBox<String> flightCombo  = new JComboBox<>();
    public JButton           loadButton   = new JButton("Load Seats");
    public JButton           releaseButton= new JButton("Release Seat");
    public JButton           refreshButton= new JButton("↺ Refresh");
    public JButton           backButton   = new JButton("← Back");

    public JLabel  summaryLabel = new JLabel("Select a flight to view its seat map.");

    public JTable            seatTable;
    public DefaultTableModel tableModel;

    private static final String[] COLUMNS = {"Seat ID", "Seat No.", "Class", "Status"};

    public SeatManagementView() {
        setTitle("AeroLink – Seat Management");
        setSize(700, 600);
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
        panel.setPreferredSize(new Dimension(0, 100));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel title = new JLabel("Seat Management");
        title.setFont(new Font("Roboto", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        controls.setOpaque(false);

        flightCombo.setFont(new Font("Roboto", Font.PLAIN, 13));
        flightCombo.setPreferredSize(new Dimension(380, 34));

        styleBtn(loadButton,    Color.WHITE,            new Color(37, 159, 222));
        loadButton.setPreferredSize(new Dimension(120, 34));

        controls.add(new JLabel("Flight:") {{
            setFont(new Font("Roboto", Font.BOLD, 13));
            setForeground(Color.WHITE);
        }});
        controls.add(flightCombo);
        controls.add(loadButton);

        summaryLabel.setFont(new Font("Roboto", Font.PLAIN, 13));
        summaryLabel.setForeground(new Color(220, 240, 255));

        panel.add(title,       BorderLayout.NORTH);
        panel.add(controls,    BorderLayout.CENTER);
        panel.add(summaryLabel,BorderLayout.SOUTH);
        return panel;
    }

    private JScrollPane buildCenter() {
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        seatTable = new JTable(tableModel);
        seatTable.setFont(new Font("Roboto", Font.PLAIN, 13));
        seatTable.setRowHeight(26);
        seatTable.getTableHeader().setFont(new Font("Roboto", Font.BOLD, 13));
        seatTable.getTableHeader().setBackground(new Color(37, 159, 222));
        seatTable.getTableHeader().setForeground(Color.WHITE);
        seatTable.setSelectionBackground(new Color(200, 230, 255));
        seatTable.setGridColor(new Color(220, 220, 220));
        seatTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        int[] w = {60, 90, 100, 100};
        for (int i = 0; i < w.length; i++)
            seatTable.getColumnModel().getColumn(i).setPreferredWidth(w[i]);

        JScrollPane scroll = new JScrollPane(seatTable);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        return scroll;
    }

    private JPanel buildFooter() {
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        left.setOpaque(false);
        styleBtn(releaseButton, new Color(255, 140, 0), Color.WHITE);
        styleBtn(refreshButton, new Color(108,117,125), Color.WHITE);
        left.add(releaseButton);
        left.add(refreshButton);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        right.setOpaque(false);
        backButton.setFont(new Font("Roboto", Font.PLAIN, 14));
        backButton.setFocusPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        right.add(backButton);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245,245,245));
        panel.setBorder(BorderFactory.createMatteBorder(1,0,0,0,new Color(220,220,220)));
        panel.add(left,  BorderLayout.WEST);
        panel.add(right, BorderLayout.EAST);
        return panel;
    }

    private void styleBtn(JButton btn, Color bg, Color fg) {
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("Roboto", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(140, 36));
    }
}
