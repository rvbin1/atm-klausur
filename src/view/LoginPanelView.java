package view;

import javax.swing.*;
import java.awt.*;

public class LoginPanelView extends JPanel {
    private final JTextField ibanField;
    private final JPasswordField pinField;
    private final JButton loginButton;
    private final JButton registerButton;

    public LoginPanelView() {
        setLayout(new GridBagLayout());
        setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        JLabel usernameLabel = new JLabel("Iban:");
        ibanField = new JTextField(20);

        JLabel passwordLabel = new JLabel("Pin:");
        pinField = new JPasswordField(20);

        loginButton = new JButton("Anmelden");
        registerButton = new JButton("Neues Konto erstellen");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        gbc.gridy = 1;
        gbc.gridwidth = 1;
        add(usernameLabel, gbc);

        gbc.gridx = 1;
        add(ibanField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(passwordLabel, gbc);

        gbc.gridx = 1;
        add(pinField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        add(buttonPanel, gbc);
    }

    public JTextField getIbanField() {
        return ibanField;
    }

    public JPasswordField getPinField() {
        return pinField;
    }

    public JButton getLoginButton() {
        return loginButton;
    }

    public JButton getRegisterButton() {
        return registerButton;
    }
}