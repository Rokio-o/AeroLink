
package com.mycompany.airlinereservationsystem;

import com.mycompany.airlinereservationsystem.view.RegisterView;
import com.mycompany.airlinereservationsystem.controller.RegisterController;


public class Runner {
    public static void main (String[] args) {
            RegisterView register = new RegisterView();
            new RegisterController(register);

    }

}




































