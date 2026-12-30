package com.mycompany.airlinereservationsystem.view;

import com.mycompany.airlinereservationsystem.model.SeatModel.Seat;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Displays a seat map grid for a single flight.
 * Booked seats are grey/disabled; available seats are clickable buttons.
 * When the passenger clicks a seat the controller reads getSelectedSeat().
 */
public class SeatSelectionView extends JFrame {

    private Seat selectedSeat = null;

    public JLabel  flightInfoLabel = new JLabel("", SwingConstants.CENTER);
    public JLabel  selectedLabel   = new JLabel("No seat selected", SwingConstants.CENTER);
    public JButton confirmButton   = new JButton("Confirm Seat");
    public JButton cancelButton    = new JButton("Cancel");

    private JPanel seatGridPanel;

    // Legend colours
    private static final Color AVAILABLE_BG  = new Color(37, 159, 222);
    private static final Color BOOKED_BG     = new Color(180, 180, 180);
    private static final Color SELECTED_BG   = new Color(0, 180, 60);
    private static final Color AISLE_COLOR   = Color.WHITE;

    public SeatSelectionView(String flightInfo) {
        setTitle("AeroLink – Seat Selection");
        setSize(760, 640);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(0, 8));
        getContentPane().setBackground(Color.WHITE);

        add(buildHeader(flightInfo), BorderLayout.NORTH);

        seatGridPanel = new JPanel();
        seatGridPanel.setBackground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(seatGridPanel);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        add(scroll, BorderLayout.CENTER);

        add(buildFooter(), BorderLayout.SOUTH);
    }

    private JPanel buildHeader(String flightInfo) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(37, 159, 222));
        panel.setPreferredSize(new Dimension(0, 70));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));

        flightInfoLabel.setText(flightInfo);
        flightInfoLabel.setFont(new Font("Roboto", Font.BOLD, 18));
        flightInfoLabel.setForeground(Color.WHITE);

        // Legend
        JPanel legend = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        legend.setOpaque(false);
        legend.add(legendItem("Available", AVAILABLE_BG));
        legend.add(legendItem("Booked",    BOOKED_BG));
        legend.add(legendItem("Selected",  SELECTED_BG));

        panel.add(flightInfoLabel, BorderLayout.WEST);
        panel.add(legend,          BorderLayout.EAST);
        return panel;
    }

    private JLabel legendItem(String text, Color color) {
        JLabel lbl = new JLabel("  " + text);
        lbl.setFont(new Font("Roboto", Font.PLAIN, 12));
        lbl.setForeground(Color.WHITE);
        lbl.setOpaque(true);
        lbl.setBackground(color);
        lbl.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));
        return lbl;
    }

    private JPanel buildFooter() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        selectedLabel.setFont(new Font("Roboto", Font.BOLD, 15));
        selectedLabel.setForeground(new Color(37, 159, 222));

        confirmButton.setBackground(new Color(37, 159, 222));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setFont(new Font("Roboto", Font.BOLD, 15));
        confirmButton.setFocusPainted(false);
        confirmButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        confirmButton.setPreferredSize(new Dimension(160, 40));

        cancelButton.setFont(new Font("Roboto", Font.PLAIN, 14));
        cancelButton.setFocusPainted(false);
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.setPreferredSize(new Dimension(100, 40));
        cancelButton.addActionListener(e -> dispose());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnPanel.setOpaque(false);
        btnPanel.add(cancelButton);
        btnPanel.add(confirmButton);

        panel.add(selectedLabel, BorderLayout.CENTER);
        panel.add(btnPanel,      BorderLayout.EAST);
        return panel;
    }

    /**
     * Renders the seat map.  Seats are laid out in rows of 6 (A-B-C | D-E-F)
     * with a visual aisle gap between columns C and D.
     */
    public void renderSeats(List<Seat> seats) {
        seatGridPanel.removeAll();

        // Figure out the max row number
        int maxRow = 0;
        for (Seat s : seats) {
            int r = extractRow(s.getSeatNo());
            if (r > maxRow) maxRow = r;
        }

        // Header row: col labels
        seatGridPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 3, 3, 3);

        char[] colLetters = {'A','B','C',' ','D','E','F'};
        for (int c = 0; c < colLetters.length; c++) {
            gbc.gridx = c + 1; gbc.gridy = 0;
            JLabel hdr = new JLabel(colLetters[c] == ' ' ? "" : String.valueOf(colLetters[c]),
                                    SwingConstants.CENTER);
            hdr.setFont(new Font("Roboto", Font.BOLD, 13));
            hdr.setPreferredSize(new Dimension(44, 24));
            seatGridPanel.add(hdr, gbc);
        }

        for (int row = 1; row <= maxRow; row++) {
            // Row number label
            gbc.gridx = 0; gbc.gridy = row;
            JLabel rowLbl = new JLabel(String.valueOf(row), SwingConstants.CENTER);
            rowLbl.setFont(new Font("Roboto", Font.PLAIN, 12));
            seatGridPanel.add(rowLbl, gbc);

            // 6 seat columns with aisle gap at index 3
            int displayCol = 1;
            for (int colIdx = 0; colIdx < colLetters.length; colIdx++) {
                gbc.gridx = colIdx + 1; gbc.gridy = row;
                if (colLetters[colIdx] == ' ') {
                    // Aisle spacer
                    JLabel aisle = new JLabel();
                    aisle.setPreferredSize(new Dimension(18, 36));
                    seatGridPanel.add(aisle, gbc);
                } else {
                    String seatNo = row + String.valueOf(colLetters[colIdx]);
                    Seat match = findSeat(seats, seatNo);
                    if (match != null) {
                        JButton btn = makeSeatButton(match);
                        seatGridPanel.add(btn, gbc);
                    } else {
                        JLabel empty = new JLabel();
                        empty.setPreferredSize(new Dimension(44, 36));
                        seatGridPanel.add(empty, gbc);
                    }
                }
            }
        }

        seatGridPanel.revalidate();
        seatGridPanel.repaint();
    }

    private JButton makeSeatButton(Seat seat) {
        JButton btn = new JButton(seat.getSeatNo());
        btn.setPreferredSize(new Dimension(44, 36));
        btn.setFont(new Font("Roboto", Font.PLAIN, 11));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(seat.isBooked() ? Cursor.DEFAULT_CURSOR : Cursor.HAND_CURSOR));
        btn.setToolTipText(seat.getSeatClass() + (seat.isBooked() ? " – Booked" : " – Available"));

        if (seat.isBooked()) {
            btn.setBackground(BOOKED_BG);
            btn.setForeground(Color.WHITE);
            btn.setEnabled(false);
        } else {
            btn.setBackground(AVAILABLE_BG);
            btn.setForeground(Color.WHITE);
            btn.addActionListener(e -> selectSeat(seat, btn));
        }
        return btn;
    }

    private void selectSeat(Seat seat, JButton btn) {
        // Reset previously selected button colour
        for (java.awt.Component c : seatGridPanel.getComponents()) {
            if (c instanceof JButton b && b.isEnabled() && !b.getBackground().equals(BOOKED_BG)) {
                b.setBackground(AVAILABLE_BG);
            }
        }
        btn.setBackground(SELECTED_BG);
        selectedSeat = seat;
        selectedLabel.setText("Selected: " + seat.getSeatNo() + "  (" + seat.getSeatClass() + ")");
    }

    private Seat findSeat(List<Seat> seats, String seatNo) {
        for (Seat s : seats) if (s.getSeatNo().equals(seatNo)) return s;
        return null;
    }

    private int extractRow(String seatNo) {
        try { return Integer.parseInt(seatNo.replaceAll("[^0-9]", "")); }
        catch (NumberFormatException e) { return 0; }
    }

    public Seat getSelectedSeat() { return selectedSeat; }
}
