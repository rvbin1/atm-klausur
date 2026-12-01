package atm;

import controller.AtmController;
import controller.LoginController;
import controller.RegistrationController;
import view.MainFrameView;

import javax.swing.*;

public class Main {
        static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {
                MainFrameView mainFrameView = new MainFrameView();
                AtmController atmController = new AtmController(mainFrameView);
                LoginController loginController = new LoginController(mainFrameView);
                RegistrationController registrationController = new RegistrationController(mainFrameView);
            });
        }
}

