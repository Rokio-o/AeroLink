package com.mycompany.airlinereservationsystem.model;

import java.sql.*;

/**
 * Data-access layer for the payments table.
 */
public class PaymentModel {

    /**
     * Records a payment and confirms the booking in a single transaction.
     * Returns the generated payment_id or -1 on failure.
     */
    public int processPayment(int bookingId, double amount, String method) {
        String insertPay   = "INSERT INTO payments (booking_id, amount, method, status, paid_at) " +
                             "VALUES (?, ?, ?, 'Paid', NOW())";
        String confirmBook = "UPDATE bookings SET status = 'Confirmed' WHERE booking_id = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                PreparedStatement payStmt = conn.prepareStatement(
                    insertPay, Statement.RETURN_GENERATED_KEYS);
                payStmt.setInt(1, bookingId);
                payStmt.setDouble(2, amount);
                payStmt.setString(3, method);
                payStmt.executeUpdate();

                ResultSet keys = payStmt.getGeneratedKeys();
                int paymentId = keys.next() ? keys.getInt(1) : -1;

                PreparedStatement confStmt = conn.prepareStatement(confirmBook);
                confStmt.setInt(1, bookingId);
                confStmt.executeUpdate();

                conn.commit();
                return paymentId;
            } catch (SQLException ex) {
                conn.rollback();
                ex.printStackTrace();
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    /** Fetches a payment record by booking_id. Returns null if not found. */
    public String getPaymentMethod(int bookingId) {
        String sql = "SELECT method FROM payments WHERE booking_id = ? ORDER BY paid_at DESC LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookingId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getString("method");
        } catch (SQLException e) { e.printStackTrace(); }
        return "N/A";
    }
}
