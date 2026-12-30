package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.model.Booking;
import com.mycompany.airlinereservationsystem.model.BookingModel;
import com.mycompany.airlinereservationsystem.model.LoginModel;
import com.mycompany.airlinereservationsystem.model.PaymentModel;
import com.mycompany.airlinereservationsystem.view.LoginView;
import com.mycompany.airlinereservationsystem.view.PassengerDashboardView;
import com.mycompany.airlinereservationsystem.view.PaymentView;
import com.mycompany.airlinereservationsystem.view.TicketView;

import javax.swing.*;

/**
 * Handles the payment screen and transitions to the ticket display on success.
 */
public class PaymentController {

    private final PaymentView  view;
    private final Booking      booking;
    private final PaymentModel paymentModel;
    private final BookingModel bookingModel;
    private final String       username;
    private final int          passengerId;

    public PaymentController(PaymentView view, Booking booking,
                             String username, int passengerId) {
        this.view         = view;
        this.booking      = booking;
        this.username     = username;
        this.passengerId  = passengerId;
        this.paymentModel = new PaymentModel();
        this.bookingModel = new BookingModel();

        populateSummary();
        attachListeners();
    }

    private void populateSummary() {
        view.setBookingSummary(
            booking.getPnr(),
            booking.getFlightNumber(),
            booking.getOrigin() + " → " + booking.getDestination(),
            booking.getDepartureTime(),
            booking.getSeatNo() + "  (" + booking.getSeatClass() + ")",
            booking.getTotalFare()
        );
    }

    private void attachListeners() {

        // Pay Now
        view.payButton.addActionListener(e -> processPayment());

        // Cancel Booking
        view.cancelButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(view,
                "Cancel this booking? The seat will be released.",
                "Confirm Cancellation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (choice == JOptionPane.YES_OPTION) {
                bookingModel.cancelBooking(booking.getBookingId());
                JOptionPane.showMessageDialog(view,
                    "Booking cancelled. Your seat has been released.",
                    "Cancelled", JOptionPane.INFORMATION_MESSAGE);
                view.dispose();
                returnToDashboard();
            }
        });
    }

    private void processPayment() {
        String method = (String) view.methodCombo.getSelectedItem();

        int paymentId = paymentModel.processPayment(
            booking.getBookingId(), booking.getTotalFare(), method);

        if (paymentId < 0) {
            JOptionPane.showMessageDialog(view,
                "Payment processing failed. Please try again.",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        view.dispose();
        showTicket(method);
    }

    private void showTicket(String paymentMethod) {
        // Reload booking to get Confirmed status
        Booking confirmed = bookingModel.getBookingById(booking.getBookingId());
        if (confirmed == null) confirmed = booking;

        TicketView ticket = new TicketView();
        ticket.setTicketData(
            confirmed.getPnr(),
            username,
            confirmed.getFlightNumber(),
            confirmed.getOrigin(),
            confirmed.getDestination(),
            confirmed.getDepartureTime(),
            confirmed.getArrivalTime(),
            confirmed.getSeatNo()   != null ? confirmed.getSeatNo()   : "-",
            confirmed.getSeatClass()!= null ? confirmed.getSeatClass(): "-",
            confirmed.getTotalFare(),
            paymentMethod,
            confirmed.getStatus()
        );

        // "Back to Dashboard" wires to passenger dashboard
        ticket.backToDashboard.addActionListener(e -> {
            ticket.dispose();
            returnToDashboard();
        });
        ticket.closeButton.addActionListener(e -> {
            ticket.dispose();
            returnToDashboard();
        });
        ticket.setVisible(true);
    }

    private void returnToDashboard() {
        PassengerDashboardView dashboard = new PassengerDashboardView();
        new PassengerDashboardController(dashboard, passengerId, username);
        dashboard.setVisible(true);
    }
}
