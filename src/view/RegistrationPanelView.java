package view;

import javax.swing.*;
import java.awt.*;

public class RegistrationPanelView extends JPanel {

    private final JButton cancelButton;

    public RegistrationPanelView() {
        setLayout(new GridBagLayout());
        setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Registration", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));

        JLabel bankLabel = new JLabel("Bank");
        JComboBox bankComboBox = new JComboBox();
        bankComboBox.setModel(new DefaultComboBoxModel(new String[] {"Test Bank"}));

        JLabel surnameLabel = new JLabel("Vorname");
        JTextField surnameField = new JTextField(20);

        JLabel nameLabel = new JLabel("Nachname");
        JTextField nameField = new JTextField(20);

        JLabel yearLabel = new JLabel("Jahr");
        JComboBox yearComboBox = new JComboBox();
        yearComboBox.setModel(new DefaultComboBoxModel(new String[] {"1","2","3"}));

        JLabel monthLabel = new JLabel("Monat");
        JComboBox monthComboBox = new JComboBox();
        monthComboBox.setModel(new DefaultComboBoxModel(new String[] {"1","2","3"}));

        JLabel dayLabel = new JLabel("Tag");
        JComboBox dayComboBox = new JComboBox();
        dayComboBox.setModel(new DefaultComboBoxModel(new String[] {"1","2","3"}));

        JLabel adressLabel = new JLabel("Adresse");
        JTextArea adressField = new JTextArea(3, 20);

        cancelButton = new JButton("Abbrechen");
        JButton registerButton = new JButton("Registrieren");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        gbc.gridwidth = 1;

        gbc.gridy = 1;
        gbc.gridx = 0;
        add(bankLabel, gbc);
        gbc.gridx = 1;
        add(bankComboBox, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        add(surnameLabel, gbc);
        gbc.gridx = 1;
        add(surnameField, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        add(nameLabel, gbc);
        gbc.gridx = 1;
        add(nameField, gbc);

        gbc.gridy = 4;
        gbc.gridx = 0;
        add(dayLabel, gbc);
        gbc.gridx = 1;
        add(dayComboBox, gbc);

        gbc.gridy = 5;
        gbc.gridx = 0;
        add(monthLabel, gbc);
        gbc.gridx = 1;
        add(monthComboBox, gbc);

        gbc.gridy = 6;
        gbc.gridx = 0;
        add(yearLabel, gbc);
        gbc.gridx = 1;
        add(yearComboBox, gbc);

        gbc.gridy = 7;
        gbc.gridx = 0;
        add(adressLabel, gbc);
        gbc.gridx = 1;
        add(adressField, gbc);

        gbc.gridy = 8;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        buttonPanel.add(cancelButton);
        buttonPanel.add(registerButton);
        add(buttonPanel, gbc);
    }

    public JButton getCancelButton() {
        return cancelButton;
    }
}