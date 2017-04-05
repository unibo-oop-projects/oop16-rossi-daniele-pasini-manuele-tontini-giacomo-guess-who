package view;

import javax.swing.ImageIcon;

public interface View {

    void showView();

    void showMessage(String message);

    void showWinMessage(String message, ImageIcon aiCharacter);

}