package com.mycompany.airlinereservationsystem.view;

import javax.swing.*;
import java.awt.*;

/**
 * Passenger profile screen — view and edit personal details.
 */
public class PassengerProfileView extends JFrame {

    // ── Display / editable fields ─────────────────────────────────────────────
    public JTextField nameField      = new JTextField();
    public JTextField emailField     = new JTextField();
    public JTextField phoneField     = new JTextField();
    public JTextField birthdateField = new JTextField();   // read-only display
    public JTextField genderField    = new JTextField();   // read-only display
    public JTextField ageField       = new JTextField();   // read-only
    public JTextField addressField   = new JTextField();
    public JTextField usernameField  = new JTextField();   // read-only

    // ── Buttons ───────────────────────────────────────────────────────────────
    public JButton editButton   = new JButton("✎ Edit Profile");
    public JButton saveButton   = new JButton("💾 Save Changes");
    public JButton cancelButton = new JButton("Cancel");
    public JButton backButton   = new JButton("← Back");

    public PassengerProfileView() {
        setTitle("AeroLink – My Profile");
        setSize(600, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(Color.WHITE);

        add(buildHeader(),  BorderLayout.NORTH);
        add(buildCenter(),  BorderLayout.CENTER);
        add(buildFooter(),  BorderLayout.SOUTH);

        // Start in read-only mode
        setEditable(false);
        saveButton.setVisible(false);
        cancelButton.setVisible(false);
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(new Color(37, 159, 222));
        panel.setPreferredSize(new Dimension(0, 60));
        JLabel title = new JLabel("My Profile");
        title.setFont(new Font("Roboto", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        panel.add(title);
        return panel;
    }

    private JPanel buildCenter() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 10, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(7, 6, 7, 6);
        gbc.anchor  = GridBagConstraints.WEST;
        gbc.fill    = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Roboto", Font.BOLD, 13);
        Font fieldFont = new Font("Roboto", Font.PLAIN, 14);
        Color labelColor = new Color(70, 70, 70);

        String[] labels = {
            "Username:", "Full Name:", "Email Address:", "Phone Number:",
            "Birthdate:", "Age:", "Gender:", "Address:"
        };
        JTextField[] fields = {
            usernameField, nameField, emailField, phoneField,
            birthdateField, ageField, genderField, addressField
        };

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.weightx = 0.3;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(labelFont);
            lbl.setForeground(labelColor);
            panel.add(lbl, gbc);

            gbc.gridx = 1; gbc.weightx = 0.7;
            fields[i].setFont(fieldFont);
            fields[i].setPreferredSize(new Dimension(300, 34));
            fields[i].setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(2, 6, 2, 6)
            ));
            panel.add(fields[i], gbc);
        }

        // Username, birthdate, age, gender are always read-only
        usernameField.setEditable(false);
        birthdateField.setEditable(false);
        ageField.setEditable(false);
        genderField.setEditable(false);

        return panel;
    }

    private JPanel buildFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 12));
        panel.setBackground(new Color(248, 248, 248));
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)));

        styleBtn(backButton,   Color.WHITE,              new Color(70, 70, 70));
        styleBtn(editButton,   new Color(37, 159, 222),  Color.WHITE);
        styleBtn(saveButton,   new Color(0, 160, 60),    Color.WHITE);
        styleBtn(cancelButton, new Color(150, 150, 150), Color.WHITE);

        panel.add(backButton);
        panel.add(cancelButton);
        panel.add(saveButton);
        panel.add(editButton);
        return panel;
    }

    private void styleBtn(JButton btn, Color bg, Color fg) {
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("Roboto", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 38));
    }

    /** Switches editable fields on/off and toggles Save/Edit button visibility. */
    public void setEditable(boolean editable) {
        Color editBg  = Color.WHITE;
        Color readBg  = new Color(245, 245, 245);

        nameField.setEditable(editable);
        emailField.setEditable(editable);
        phoneField.setEditable(editable);
        addressField.setEditable(editable);

        Color bg = editable ? editBg : readBg;
        nameField.setBackground(bg);
        emailField.setBackground(bg);
        phoneField.setBackground(bg);
        addressField.setBackground(bg);

        // Always grey
        usernameField.setBackground(readBg);
        birthdateField.setBackground(readBg);
        ageField.setBackground(readBg);
        genderField.setBackground(readBg);

        editButton.setVisible(!editable);
        saveButton.setVisible(editable);
        cancelButton.setVisible(editable);
    }
}
