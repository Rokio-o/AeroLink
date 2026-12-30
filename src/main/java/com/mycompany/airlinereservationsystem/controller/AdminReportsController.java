package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.model.ReportsModel;
import com.mycompany.airlinereservationsystem.view.AdminReportsView;

import java.util.List;

public class AdminReportsController {

    private final AdminReportsView view;
    private final ReportsModel     model;

    public AdminReportsController(AdminReportsView view) {
        this.view  = view;
        this.model = new ReportsModel();

        loadAll();
        attachListeners();
    }

    // ── Load all data ─────────────────────────────────────────────────────────

    private void loadAll() {
        loadKpis();
        loadTodayFlights();
        loadRevenueByRoute();
        loadOccupancy();
    }

    private void loadKpis() {
        view.totalBookingsValue.setText(String.valueOf(model.getTotalBookings()));
        view.totalRevenueValue.setText(String.format("₱ %.0f", model.getTotalRevenue()));
        view.todayFlightsValue.setText(String.valueOf(model.getTodayFlightsCount()));
        view.totalPassengersValue.setText(String.valueOf(model.getTotalPassengers()));
    }

    private void loadTodayFlights() {
        view.todayTableModel.setRowCount(0);
        for (Object[] row : model.getTodayFlights())
            view.todayTableModel.addRow(row);
    }

    private void loadRevenueByRoute() {
        view.revenueTableModel.setRowCount(0);
        for (Object[] row : model.getRevenueByRoute())
            view.revenueTableModel.addRow(row);
    }

    private void loadOccupancy() {
        view.occupancyTableModel.setRowCount(0);
        for (Object[] row : model.getOccupancyReport())
            view.occupancyTableModel.addRow(row);
    }

    // ── Listeners ─────────────────────────────────────────────────────────────

    private void attachListeners() {
        view.refreshButton.addActionListener(e -> loadAll());
        view.backButton.addActionListener(e -> view.dispose());
    }
}
