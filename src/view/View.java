package view;

import javax.swing.ImageIcon;

import model.Question;

public interface View {

    void showView();

    void showMessage(String message);

    void showWinMessage(String message, ImageIcon aiCharacter);

    void rePaint();

    void showQuestion(Question question);

}