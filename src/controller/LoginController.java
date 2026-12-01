package controller;

import view.MainFrameView;

import javax.swing.JOptionPane;

public class LoginController {
    private final MainFrameView mainFrameView;

    public LoginController(MainFrameView mainFrameView) {
        this.mainFrameView = mainFrameView;

        this.getMainFrameView().getLoginPanelView().getRegisterButton()
                .addActionListener(e -> {
                    getMainFrameView().showRegisterPanelView();
                });

    }


    public MainFrameView getMainFrameView() {
        return mainFrameView;
    }


}