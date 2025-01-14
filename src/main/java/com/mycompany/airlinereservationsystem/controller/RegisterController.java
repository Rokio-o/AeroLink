
package com.mycompany.airlinereservationsystem.controller;
import com.mycompany.airlinereservationsystem.view.LoginView;
import com.mycompany.airlinereservationsystem.view.RegisterView;
import com.mycompany.airlinereservationsystem.model.LoginModel;


    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

    public class RegisterController {
        private RegisterView view;

        // Constructor
        public RegisterController(RegisterView view) {
            this.view= view;
            
            // Register Button
            view.registerButton.addActionListener(e ->{
                // Get all the user data
                String name = view.nameField.getText().trim();
                String age = view.ageField.getText().trim();
                String month = (String) view.monthDropdown.getSelectedItem();
                String day = (String) view.dayDropdown.getSelectedItem();
                String years = (String) view.yearsDropdown.getSelectedItem();
                String gender = view.genderGroup.getSelection() != null? view.genderGroup.getSelection().getActionCommand(): "";
                String address = view.addressTextArea.getText().trim();
                String contact = view.contactNumTextField.getText().trim();
                String email = view.emailTextField.getText().trim();
                
                // Validate data inputs
                if (name.isEmpty() || age.isEmpty() || gender.isEmpty() || address.isEmpty() || contact.isEmpty() || email.isEmpty()) {
                    JOptionPane.showMessageDialog(view, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                else if (!age.matches("\\d+")) {
                    JOptionPane.showMessageDialog(view, "Age must be a valid number." , "Error", JOptionPane.ERROR_MESSAGE);
                }
                else if (!contact.matches("\\d+")) {
                    JOptionPane.showMessageDialog(view, "Contact number must be numeric", "Error" , JOptionPane.ERROR_MESSAGE);
                }
                else
                {
                    // another frame will generate contain all the inputted info and a unique id generated
                    // for the meantime
                    JOptionPane.showMessageDialog(view, "Registration Successful!" , "Success", JOptionPane.INFORMATION_MESSAGE);
                    // go back to the login
                    
                }
            });
            

            // Reset Button
            view.resetButton.addActionListener(e -> {
                view.nameField.setText("");
                view.ageField.setText("");
                view.monthDropdown.setSelectedIndex(0);
                view.dayDropdown.setSelectedIndex(0);
                view.yearsDropdown.setSelectedIndex(0);
                view.genderGroup.clearSelection();
                view.addressTextArea.setText("");
                view.contactNumTextField.setText("");
                view.emailTextField.setText("");
        });
            
            // Back button
            view.backButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    navigateLoginView();
                }
            });
        }
        
            // Method for generating login window
            public void navigateLoginView() {
                view.dispose();
                // Initialize LoginView
                LoginView login = new LoginView();
                new LoginController(new LoginModel("", ""), login);
                login.setVisible(true);
                
            }

    }
