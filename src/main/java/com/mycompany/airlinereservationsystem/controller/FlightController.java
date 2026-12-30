package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.model.Flight;
import com.mycompany.airlinereservationsystem.model.FlightModel;
import com.mycompany.airlinereservationsystem.view.FlightManagementView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.util.List;

public class FlightController {

    private final FlightManagementView view;
    private final FlightModel          model;

    // Keeps the aircraft option list in sync with what's shown in the combo box.
    // Format: "id: Model Name"
    private List<String> aircraftOptions;

    public FlightController(FlightManagementView view) {
        this.view  = view;
        this.model = new FlightModel();

        loadAircraftOptions();
        loadFlights();
        attachListeners();
    }

    // ── Data loading ──────────────────────────────────────────────────────────

    private void loadAircraftOptions() {
        aircraftOptions = model.getAircraftOptions();
        view.dlgAircraft.removeAllItems();
        for (String opt : aircraftOptions) view.dlgAircraft.addItem(opt);
    }

    private void loadFlights() {
        List<Flight> flights = model.getAllFlights();
        populateTable(flights);
    }

    private void populateTable(List<Flight> flights) {
        DefaultTableModel tm = view.tableModel;
        tm.setRowCount(0);
        for (Flight f : flights) {
            tm.addRow(new Object[]{
                f.getFlightId(),
                f.getFlightNumber(),
                f.getOrigin(),
                f.getDestination(),
                f.getDepartureTime(),
                f.getArrivalTime(),
                f.getAircraftModel() != null ? f.getAircraftModel() : "-",
                f.getStatus(),
                String.format("%.2f", f.getBaseFare())
            });
        }
    }

    // ── Event wiring ──────────────────────────────────────────────────────────

    private void attachListeners() {

        // Add
        view.addButton.addActionListener(e -> openAddDialog());

        // Edit
        view.editButton.addActionListener(e -> openEditDialog());

        // Delete
        view.deleteButton.addActionListener(e -> deleteSelected());

        // Refresh
        view.refreshButton.addActionListener(e -> loadFlights());

        // Search / filter
        view.searchButton.addActionListener(e -> filterTable());
        view.searchField.addActionListener(e -> filterTable());

        // Back
        view.backButton.addActionListener(e -> view.dispose());
    }

    // ── Add ───────────────────────────────────────────────────────────────────

    private void openAddDialog() {
        clearDialogFields();
        JDialog dlg = view.buildFlightDialog("Add Flight");

        // Wire save button inside the dialog
        JButton saveBtn = findSaveButton(dlg);
        if (saveBtn != null) {
            saveBtn.addActionListener(ev -> {
                Flight f = readDialogFields();
                if (f == null) return;
                int newId = model.addFlight(f);
                if (newId > 0) {
                    model.generateSeatsForFlight(newId, f.getAircraftId());
                    JOptionPane.showMessageDialog(dlg, "Flight added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dlg.dispose();
                    loadFlights();
                } else {
                    JOptionPane.showMessageDialog(dlg, "Failed to add flight. Check the flight number is unique.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });
        }
        dlg.setVisible(true);
    }

    // ── Edit ──────────────────────────────────────────────────────────────────

    private void openEditDialog() {
        int row = view.flightTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(view, "Please select a flight to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int flightId = (int) view.tableModel.getValueAt(view.flightTable.convertRowIndexToModel(row), 0);
        Flight existing = model.getFlightById(flightId);
        if (existing == null) return;

        // Pre-fill dialog
        view.dlgFlightNo.setText(existing.getFlightNumber());
        view.dlgOrigin.setText(existing.getOrigin());
        view.dlgDestination.setText(existing.getDestination());
        view.dlgDeparture.setText(existing.getDepartureTime());
        view.dlgArrival.setText(existing.getArrivalTime());
        selectAircraftInCombo(existing.getAircraftId());
        view.dlgStatus.setSelectedItem(existing.getStatus());
        view.dlgBaseFare.setText(String.valueOf(existing.getBaseFare()));

        JDialog dlg = view.buildFlightDialog("Edit Flight – " + existing.getFlightNumber());

        JButton saveBtn = findSaveButton(dlg);
        if (saveBtn != null) {
            saveBtn.addActionListener(ev -> {
                Flight updated = readDialogFields();
                if (updated == null) return;
                updated.setFlightId(flightId);
                if (model.updateFlight(updated)) {
                    JOptionPane.showMessageDialog(dlg, "Flight updated.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dlg.dispose();
                    loadFlights();
                } else {
                    JOptionPane.showMessageDialog(dlg, "Update failed.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });
        }
        dlg.setVisible(true);
    }

    // ── Delete ────────────────────────────────────────────────────────────────

    private void deleteSelected() {
        int row = view.flightTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(view, "Please select a flight to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int modelRow = view.flightTable.convertRowIndexToModel(row);
        int flightId = (int) view.tableModel.getValueAt(modelRow, 0);
        String flightNo = (String) view.tableModel.getValueAt(modelRow, 1);

        int confirm = JOptionPane.showConfirmDialog(view,
            "Delete flight " + flightNo + "? All associated seats and bookings will also be removed.",
            "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            if (model.deleteFlight(flightId)) {
                loadFlights();
                JOptionPane.showMessageDialog(view, "Flight deleted.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(view, "Delete failed.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ── Search / filter ───────────────────────────────────────────────────────

    private void filterTable() {
        String keyword = view.searchField.getText().trim().toLowerCase();
        if (keyword.isEmpty()) { loadFlights(); return; }

        // Apply a RowFilter so we don't re-query the DB for a simple keyword search
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(view.tableModel);
        view.flightTable.setRowSorter(sorter);
        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + keyword));
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private void clearDialogFields() {
        view.dlgFlightNo.setText("");
        view.dlgOrigin.setText("");
        view.dlgDestination.setText("");
        view.dlgDeparture.setText("");
        view.dlgArrival.setText("");
        view.dlgStatus.setSelectedIndex(0);
        view.dlgBaseFare.setText("");
        if (view.dlgAircraft.getItemCount() > 0) view.dlgAircraft.setSelectedIndex(0);
    }

    private void selectAircraftInCombo(int aircraftId) {
        for (int i = 0; i < view.dlgAircraft.getItemCount(); i++) {
            String item = (String) view.dlgAircraft.getItemAt(i);
            if (item.startsWith(aircraftId + ":")) {
                view.dlgAircraft.setSelectedIndex(i);
                return;
            }
        }
    }

    /** Reads and validates dialog fields. Returns null if validation fails. */
    private Flight readDialogFields() {
        String flightNo  = view.dlgFlightNo.getText().trim();
        String origin    = view.dlgOrigin.getText().trim();
        String dest      = view.dlgDestination.getText().trim();
        String dep       = view.dlgDeparture.getText().trim();
        String arr       = view.dlgArrival.getText().trim();
        String fareStr   = view.dlgBaseFare.getText().trim();
        String status    = (String) view.dlgStatus.getSelectedItem();
        String acOption  = (String) view.dlgAircraft.getSelectedItem();

        if (flightNo.isEmpty() || origin.isEmpty() || dest.isEmpty() || dep.isEmpty() || arr.isEmpty() || fareStr.isEmpty()) {
            JOptionPane.showMessageDialog(view, "All fields are required.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        if (!dep.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}") ||
            !arr.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}")) {
            JOptionPane.showMessageDialog(view, "Date/time must be in format: yyyy-MM-dd HH:mm", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
        double fare;
        try {
            fare = Double.parseDouble(fareStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Base fare must be a number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }

        int aircraftId = 0;
        if (acOption != null) {
            try { aircraftId = Integer.parseInt(acOption.split(":")[0].trim()); }
            catch (NumberFormatException ignored) {}
        }

        Flight f = new Flight();
        f.setFlightNumber(flightNo);
        f.setOrigin(origin);
        f.setDestination(dest);
        f.setDepartureTime(dep);
        f.setArrivalTime(arr);
        f.setAircraftId(aircraftId);
        f.setStatus(status != null ? status : "Scheduled");
        f.setBaseFare(fare);
        return f;
    }

    private JButton findSaveButton(JDialog dlg) {
        return findButton(dlg.getContentPane(), "saveBtn");
    }

    private JButton findButton(java.awt.Container container, String name) {
        for (java.awt.Component c : container.getComponents()) {
            if (c instanceof JButton btn && name.equals(btn.getName())) return btn;
            if (c instanceof java.awt.Container child) {
                JButton found = findButton(child, name);
                if (found != null) return found;
            }
        }
        return null;
    }
}
