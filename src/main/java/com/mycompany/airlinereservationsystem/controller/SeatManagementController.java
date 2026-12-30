package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.model.Flight;
import com.mycompany.airlinereservationsystem.model.FlightModel;
import com.mycompany.airlinereservationsystem.model.SeatModel;
import com.mycompany.airlinereservationsystem.model.SeatModel.Seat;
import com.mycompany.airlinereservationsystem.view.SeatManagementView;

import javax.swing.*;
import java.util.List;

public class SeatManagementController {

    private final SeatManagementView view;
    private final SeatModel          seatModel;
    private final FlightModel        flightModel;

    // Parallel list to map combo index → flight_id
    private List<Flight> flights;

    public SeatManagementController(SeatManagementView view) {
        this.view        = view;
        this.seatModel   = new SeatModel();
        this.flightModel = new FlightModel();

        loadFlightCombo();
        attachListeners();
    }

    private void loadFlightCombo() {
        flights = flightModel.getAllFlights();
        view.flightCombo.removeAllItems();
        for (Flight f : flights) {
            view.flightCombo.addItem(
                f.getFlightNumber() + "  " + f.getOrigin() + " → " + f.getDestination() +
                "  (" + f.getDepartureTime() + ")");
        }
    }

    private void attachListeners() {
        view.loadButton.addActionListener(e -> loadSeats());
        view.refreshButton.addActionListener(e -> loadSeats());
        view.releaseButton.addActionListener(e -> releaseSeat());
        view.backButton.addActionListener(e -> view.dispose());
    }

    private void loadSeats() {
        int idx = view.flightCombo.getSelectedIndex();
        if (idx < 0 || flights.isEmpty()) return;

        Flight flight = flights.get(idx);
        List<Seat> seats = seatModel.getSeatsForFlight(flight.getFlightId());

        view.tableModel.setRowCount(0);
        int booked = 0;
        for (Seat s : seats) {
            if (s.isBooked()) booked++;
            view.tableModel.addRow(new Object[]{
                s.getSeatId(),
                s.getSeatNo(),
                s.getSeatClass(),
                s.isBooked() ? "Booked" : "Available"
            });
        }
        view.summaryLabel.setText(
            flight.getFlightNumber() + "  |  " + booked + " booked,  " +
            (seats.size() - booked) + " available,  " + seats.size() + " total");
    }

    private void releaseSeat() {
        int row = view.seatTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(view, "Please select a seat to release.",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int modelRow = view.seatTable.convertRowIndexToModel(row);
        int seatId   = (int) view.tableModel.getValueAt(modelRow, 0);
        String seatNo = (String) view.tableModel.getValueAt(modelRow, 1);
        String status = (String) view.tableModel.getValueAt(modelRow, 3);

        if ("Available".equals(status)) {
            JOptionPane.showMessageDialog(view, "Seat " + seatNo + " is already available.",
                "Already Available", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(view,
            "Release seat " + seatNo + "? This will mark it as available.",
            "Confirm Release", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            if (seatModel.releaseSeat(seatId)) {
                JOptionPane.showMessageDialog(view, "Seat " + seatNo + " released.",
                    "Released", JOptionPane.INFORMATION_MESSAGE);
                loadSeats();
            } else {
                JOptionPane.showMessageDialog(view, "Failed to release seat.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
