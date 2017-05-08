package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class WinDialog extends MyDialog {
    private static final double DIALOG_WITDTHPROP = 0.5;
    private static final double DIALOG_HEIGHTPROP = 0.6;
    private static final int ICON_TEXT_GAP = 15;

    final JButton jbClose;
    final JButton jbPlay;

    public WinDialog(Frame parent, final String message, final ImageIcon aiCharacter, Font font) {
        super(parent);
        final JLabel lblMessage = new JLabel();
        final JLabel lblRestartMessage = new JLabel("Vuoi riniziare la partita?");
        jbClose = new JButton("no");
        jbPlay = new JButton("si");
        setButtonProperties(jbClose);
        setButtonProperties(jbPlay);
        jbPlay.setFont(font);
        jbClose.setFont(font);
        lblMessage.setFont(font);
        lblMessage.setForeground(Color.WHITE);
        lblRestartMessage.setFont(font);
        lblRestartMessage.setForeground(Color.WHITE);
        lblMessage.setText(message);
        lblMessage.setIconTextGap(ICON_TEXT_GAP);
        lblMessage.setIcon(aiCharacter);
        lblMessage.setHorizontalTextPosition(JLabel.CENTER);
        lblMessage.setVerticalTextPosition(JLabel.TOP);
        this.add(lblMessage);
        this.add(lblRestartMessage);
        this.add(jbPlay);
        this.add(jbClose);

    }

    public JButton getPlayButton() {
        return jbPlay;
    }

    public JButton getCloseButton() {
        return jbClose;
    }

    protected Dimension getDialogDimension(final Frame parent) {
        return new Dimension((int) (parent.getWidth() * DIALOG_WITDTHPROP),
                (int) (parent.getHeight() * DIALOG_HEIGHTPROP));
    }

}
