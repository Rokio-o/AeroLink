package com.mycompany.airlinereservationsystem.controller;

import com.mycompany.airlinereservationsystem.model.PassengerModel;
import com.mycompany.airlinereservationsystem.view.PassengerProfileView;

import javax.swing.*;

public class PassengerProfileController {

    private final PassengerProfileView view;
    private final PassengerModel       model;
    private final int                  passengerId;

    // Snapshot used to restore fields on cancel
    private String[] snapshot;

    public PassengerProfileController(PassengerProfileView view, int passengerId) {
        this.view        = view;
        this.model       = new PassengerModel();
        this.passengerId = passengerId;

        loadProfile();
        attachListeners();
    }

    // ── Load ──────────────────────────────────────────────────────────────────

    private void loadProfile() {
        String[] data = model.getPassengerById(passengerId);
        if (data == null) {
            JOptionPane.showMessageDialog(view, "Could not load profile data.",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        snapshot = data;
        populateFields(data);
    }

    private void populateFields(String[] data) {
        // data: [0]username [1]full_name [2]email [3]phone
        //       [4]birthdate [5]age [6]gender [7]address
        view.usernameField.setText(data[0]);
        view.nameField.setText(data[1]);
        view.emailField.setText(data[2]);
        view.phoneField.setText(data[3]);
        view.birthdateField.setText(data[4]);
        view.ageField.setText(data[5]);
        view.genderField.setText(data[6]);
        view.addressField.setText(data[7]);
    }

    // ── Listeners ─────────────────────────────────────────────────────────────

    private void attachListeners() {

        view.editButton.addActionListener(e -> {
            view.setEditable(true);
        });

        view.cancelButton.addActionListener(e -> {
            if (snapshot != null) populateFields(snapshot);
            view.setEditable(false);
        });

        view.saveButton.addActionListener(e -> saveProfile());

        view.backButton.addActionListener(e -> view.dispose());
    }

    // ── Save ──────────────────────────────────────────────────────────────────

    private void saveProfile() {
        String name    = view.nameField.getText().trim();
        String email   = view.emailField.getText().trim();
        String phone   = view.phoneField.getText().trim();
        String address = view.addressField.getText().trim();

        // Validation
        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Name and email are required.",
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(view, "Please enter a valid email address.",
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!phone.isEmpty() && !phone.matches("\\d{11}")) {
            JOptionPane.showMessageDialog(view, "Phone number must be 11 digits.",
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (model.isEmailTakenByOther(email, passengerId)) {
            JOptionPane.showMessageDialog(view, "That email is already used by another account.",
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (model.updatePassenger(passengerId, name, email, phone, address)) {
            JOptionPane.showMessageDialog(view, "Profile updated successfully.",
                "Saved", JOptionPane.INFORMATION_MESSAGE);
            loadProfile();          // refresh snapshot
            view.setEditable(false);
        } else {
            JOptionPane.showMessageDialog(view, "Failed to save changes. Please try again.",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
