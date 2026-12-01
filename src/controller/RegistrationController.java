package controller;

import view.MainFrameView;
import view.RegistrationPanelView;

import javax.swing.JOptionPane;

public class RegistrationController {
    private final MainFrameView mainFrameView;

    public RegistrationController(MainFrameView mainFrameView) {
        this.mainFrameView = mainFrameView;


        getMainFrameView().getRegistrationPanelView().getCancelButton()
                .addActionListener(e -> {
                    getMainFrameView().showLoginPanelView();
                });
    }

    public MainFrameView getMainFrameView() {
        return this.mainFrameView;
    }
}