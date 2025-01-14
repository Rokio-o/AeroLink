package com.mycompany.airlinereservationsystem;

import com.mycompany.airlinereservationsystem.view.LoginView;
import com.mycompany.airlinereservationsystem.model.LoginModel;
import com.mycompany.airlinereservationsystem.controller.LoginController;
import com.mycompany.airlinereservationsystem.controller.RegisterController;

public class Main {
    public static void main (String [] args) {
        LoginModel model = new LoginModel("","");
        LoginView view = new LoginView();
        new LoginController (model,view);

        view.setVisible(true);
    }
}