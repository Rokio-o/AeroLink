package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.model.Flight;
import com.mycompany.airlinereservationsystem.model.SeatModel;
import com.mycompany.airlinereservationsystem.model.SeatModel.Seat;
import com.mycompany.airlinereservationsystem.view.SeatSelectionView;

import javax.swing.*;
import java.util.List;
import java.util.function.Consumer;

/**
 * Controls the seat selection screen.
 *
 * Usage:
 *   SeatSelectionView view = new SeatSelectionView(flightInfo);
 *   new SeatController(view, flight, seat -> { ... use seat ... });
 *   view.setVisible(true);
 *
 * The onSeatConfirmed callback receives the chosen Seat (never null).
 */
public class SeatController {

    private final SeatSelectionView  view;
    private final SeatModel          model;
    private final Consumer<Seat>     onSeatConfirmed;

    public SeatController(SeatSelectionView view, Flight flight, Consumer<Seat> onSeatConfirmed) {
        this.view            = view;
        this.model           = new SeatModel();
        this.onSeatConfirmed = onSeatConfirmed;

        List<Seat> seats = model.getSeatsForFlight(flight.getFlightId());
        view.renderSeats(seats);

        view.confirmButton.addActionListener(e -> confirmSelection());
        view.cancelButton.addActionListener(e -> view.dispose());
    }

    private void confirmSelection() {
        Seat seat = view.getSelectedSeat();
        if (seat == null) {
            JOptionPane.showMessageDialog(view, "Please select a seat before confirming.",
                "No Seat Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        view.dispose();
        onSeatConfirmed.accept(seat);
    }
}
