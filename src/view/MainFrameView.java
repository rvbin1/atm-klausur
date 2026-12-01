package view;

import enums.Views;
import view.RegistrationPanelView;
import view.LoginPanelView;

import javax.swing.*;
import java.awt.*;

public class MainFrameView extends JFrame {

    private final JPanel mainPanel;
    private final LoginPanelView loginPanelView = new LoginPanelView();
    private final RegistrationPanelView registrationPanelView = new RegistrationPanelView();

    public MainFrameView() {
        super.setTitle("ATM");
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        super.setSize(1000, 600);
        super.setLocationRelativeTo(null);

        mainPanel = new JPanel(new CardLayout());

        this.getMainPanel().add(this.getLoginPanelView(), Views.LOGIN.name());
        this.getMainPanel().add(this.getRegistrationPanelView(), Views.REGISTRATION.name());


        super.add(getMainPanel());

        this.showLoginPanelView();

        super.setVisible(true);
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public LoginPanelView getLoginPanelView() {
        return loginPanelView;
    }

    public RegistrationPanelView getRegistrationPanelView() {
        return registrationPanelView;
    }

    public void showLoginPanelView() {
        CardLayout cardLayout = (CardLayout) getMainPanel().getLayout();
        cardLayout.show(getMainPanel(), Views.LOGIN.name());
    }

    public void showRegisterPanelView() {
        CardLayout cardLayout = (CardLayout) getMainPanel().getLayout();
        cardLayout.show(getMainPanel(), Views.REGISTRATION.name());
    }

    public void showMainChatView() {
        CardLayout cardLayout = (CardLayout) getMainPanel().getLayout();
        cardLayout.show(getMainPanel(), Views.ATM.name());
    }
}