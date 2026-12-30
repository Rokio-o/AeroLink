package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.model.*;
import com.mycompany.airlinereservationsystem.model.SeatModel.Seat;
import com.mycompany.airlinereservationsystem.view.*;

import javax.swing.*;
import java.util.List;

/**
 * Controls the flight search + booking initiation flow for passengers.
 *
 * Flow:
 *   1. Passenger searches flights → results shown in table.
 *   2. Passenger selects a flight and clicks "Book Selected Flight".
 *   3. SeatSelectionView opens → passenger picks a seat.
 *   4. Fare summary dialog shown → passenger confirms.
 *   5. BookingModel.createBooking() called → Pending booking created.
 *   6. PaymentView opens to complete payment.
 */
public class FlightSearchController {

    private final FlightSearchView view;
    private final FlightModel      flightModel;
    private final BookingModel     bookingModel;
    private final SeatModel        seatModel;
    private final int              passengerId;
    private final String           username;

    public FlightSearchController(FlightSearchView view, int passengerId, String username) {
        this.view         = view;
        this.passengerId  = passengerId;
        this.username     = username;
        this.flightModel  = new FlightModel();
        this.bookingModel = new BookingModel();
        this.seatModel    = new SeatModel();

        // Load all scheduled flights on open
        searchFlights("", "", "");
        attachListeners();
    }

    private void attachListeners() {

        view.searchButton.addActionListener(e -> {
            String origin = view.originField.getText().trim();
            String dest   = view.destinationField.getText().trim();
            String date   = view.dateField.getText().trim();
            searchFlights(origin, dest, date);
        });

        view.clearButton.addActionListener(e -> {
            view.originField.setText("");
            view.destinationField.setText("");
            view.dateField.setText("");
            searchFlights("", "", "");
        });

        view.bookButton.addActionListener(e -> initiateBooking());

        view.backButton.addActionListener(e -> view.dispose());
    }

    // ── Search ────────────────────────────────────────────────────────────────

    private void searchFlights(String origin, String dest, String date) {
        List<Flight> flights = flightModel.searchFlights(origin, dest, date);
        view.tableModel.setRowCount(0);
        for (Flight f : flights) {
            int available = seatModel.getAvailableCount(f.getFlightId());
            view.tableModel.addRow(new Object[]{
                f.getFlightId(),
                f.getFlightNumber(),
                f.getOrigin(),
                f.getDestination(),
                f.getDepartureTime(),
                f.getArrivalTime(),
                f.getAircraftModel() != null ? f.getAircraftModel() : "-",
                f.getStatus(),
                String.format("%.2f", f.getBaseFare()),
                available
            });
        }
        if (flights.isEmpty()) {
            JOptionPane.showMessageDialog(view,
                "No available flights found for the given criteria.",
                "No Results", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ── Booking initiation ────────────────────────────────────────────────────

    private void initiateBooking() {
        int row = view.flightTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(view, "Please select a flight to book.",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int flightId = (int) view.tableModel.getValueAt(
            view.flightTable.convertRowIndexToModel(row), 0);
        int seatsLeft = (int) view.tableModel.getValueAt(
            view.flightTable.convertRowIndexToModel(row), 9);

        if (seatsLeft == 0) {
            JOptionPane.showMessageDialog(view, "This flight is fully booked.",
                "No Seats", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Flight flight = flightModel.getFlightById(flightId);
        if (flight == null) return;

        // Open seat selection
        String flightInfo = flight.getFlightNumber() + "  " +
                            flight.getOrigin() + " → " + flight.getDestination() +
                            "  |  " + flight.getDepartureTime();
        SeatSelectionView seatView = new SeatSelectionView(flightInfo);
        new SeatController(seatView, flight, seat -> confirmBooking(flight, seat));
        seatView.setVisible(true);
    }

    private void confirmBooking(Flight flight, Seat seat) {
        double fare = bookingModel.calculateFare(flight.getBaseFare(), seat.getSeatClass());

        String msg = String.format(
            "<html><b>Booking Summary</b><br><br>" +
            "Flight:&nbsp;&nbsp;&nbsp;&nbsp;%s&nbsp;&nbsp;%s → %s<br>" +
            "Departure:&nbsp;&nbsp;%s<br>" +
            "Seat:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;%s&nbsp;&nbsp;(%s)<br>" +
            "Total Fare:&nbsp;₱%.2f<br><br>" +
            "Proceed to payment?</html>",
            flight.getFlightNumber(), flight.getOrigin(), flight.getDestination(),
            flight.getDepartureTime(), seat.getSeatNo(), seat.getSeatClass(), fare
        );

        int choice = JOptionPane.showConfirmDialog(view, msg,
            "Confirm Booking", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (choice != JOptionPane.YES_OPTION) return;

        int bookingId = bookingModel.createBooking(
            passengerId, flight.getFlightId(), seat.getSeatId(), seat.getSeatClass(), fare);

        if (bookingId < 0) {
            JOptionPane.showMessageDialog(view,
                "Booking failed — the seat may have just been taken. Please try again.",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Proceed to payment
        Booking booking = bookingModel.getBookingById(bookingId);
        PaymentView payView = new PaymentView();
        new PaymentController(payView, booking, username, passengerId);
        payView.setVisible(true);
        view.dispose();
    }
}
