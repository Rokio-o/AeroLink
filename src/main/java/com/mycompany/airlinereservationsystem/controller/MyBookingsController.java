package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.model.Booking;
import com.mycompany.airlinereservationsystem.model.BookingModel;
import com.mycompany.airlinereservationsystem.model.PaymentModel;
import com.mycompany.airlinereservationsystem.view.MyBookingsView;
import com.mycompany.airlinereservationsystem.view.TicketView;

import javax.swing.*;
import java.util.List;

public class MyBookingsController {

    private final MyBookingsView view;
    private final BookingModel   bookingModel;
    private final PaymentModel   paymentModel;
    private final int            passengerId;
    private final String         username;

    private List<Booking> currentBookings;

    public MyBookingsController(MyBookingsView view, int passengerId, String username) {
        this.view         = view;
        this.passengerId  = passengerId;
        this.username     = username;
        this.bookingModel = new BookingModel();
        this.paymentModel = new PaymentModel();

        loadBookings();
        attachListeners();
    }

    // ── Data loading ──────────────────────────────────────────────────────────

    private void loadBookings() {
        currentBookings = bookingModel.getBookingsByPassenger(passengerId);
        applyFilter();
    }

    private void applyFilter() {
        String filter = (String) view.statusFilter.getSelectedItem();
        view.tableModel.setRowCount(0);
        for (Booking b : currentBookings) {
            if ("All".equals(filter) || filter.equals(b.getStatus())) {
                view.tableModel.addRow(new Object[]{
                    b.getBookingId(),
                    b.getPnr(),
                    b.getFlightNumber(),
                    b.getOrigin() + " → " + b.getDestination(),
                    b.getDepartureTime(),
                    b.getSeatNo()   != null ? b.getSeatNo()   : "-",
                    b.getSeatClass()!= null ? b.getSeatClass(): "-",
                    String.format("%.2f", b.getTotalFare()),
                    b.getStatus(),
                    b.getBookingDate()
                });
            }
        }
    }

    // ── Listeners ─────────────────────────────────────────────────────────────

    private void attachListeners() {

        view.statusFilter.addActionListener(e -> applyFilter());

        view.refreshButton.addActionListener(e -> loadBookings());

        view.viewTicketButton.addActionListener(e -> viewTicket());

        view.cancelBkButton.addActionListener(e -> cancelBooking());

        view.backButton.addActionListener(e -> view.dispose());
    }

    // ── View ticket ───────────────────────────────────────────────────────────

    private void viewTicket() {
        Booking b = getSelectedBooking();
        if (b == null) return;

        if ("Cancelled".equals(b.getStatus())) {
            JOptionPane.showMessageDialog(view,
                "Cannot display a ticket for a cancelled booking.",
                "Cancelled Booking", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String method = paymentModel.getPaymentMethod(b.getBookingId());

        TicketView ticket = new TicketView();
        ticket.setTicketData(
            b.getPnr(), username,
            b.getFlightNumber(),
            b.getOrigin(), b.getDestination(),
            b.getDepartureTime(), b.getArrivalTime(),
            b.getSeatNo()    != null ? b.getSeatNo()    : "-",
            b.getSeatClass() != null ? b.getSeatClass() : "-",
            b.getTotalFare(), method, b.getStatus()
        );
        ticket.backToDashboard.setText("Back to My Bookings");
        ticket.backToDashboard.addActionListener(e -> ticket.dispose());
        ticket.closeButton.addActionListener(e -> ticket.dispose());
        ticket.setVisible(true);
    }

    // ── Cancel booking ────────────────────────────────────────────────────────

    private void cancelBooking() {
        Booking b = getSelectedBooking();
        if (b == null) return;

        if ("Cancelled".equals(b.getStatus())) {
            JOptionPane.showMessageDialog(view, "This booking is already cancelled.",
                "Already Cancelled", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(view,
            String.format("<html>Cancel booking <b>%s</b>?<br>" +
                "Flight: %s  |  Seat: %s<br><br>" +
                "The seat will be released.</html>",
                b.getPnr(), b.getFlightNumber(),
                b.getSeatNo() != null ? b.getSeatNo() : "-"),
            "Confirm Cancellation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            if (bookingModel.cancelBooking(b.getBookingId())) {
                JOptionPane.showMessageDialog(view, "Booking cancelled successfully.",
                    "Cancelled", JOptionPane.INFORMATION_MESSAGE);
                loadBookings();
            } else {
                JOptionPane.showMessageDialog(view, "Cancellation failed. Please try again.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ── Helper ────────────────────────────────────────────────────────────────

    private Booking getSelectedBooking() {
        int row = view.bookingTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(view, "Please select a booking first.",
                "No Selection", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        int bookingId = (int) view.tableModel.getValueAt(
            view.bookingTable.convertRowIndexToModel(row), 0);
        return bookingModel.getBookingById(bookingId);
    }
}
