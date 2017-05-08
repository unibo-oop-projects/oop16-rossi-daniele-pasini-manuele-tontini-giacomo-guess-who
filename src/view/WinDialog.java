package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

/**
 * .
 *
 */
@SuppressWarnings("serial")
public final class WinDialog extends MyDialog {
    private static final double DIALOG_WITDTHPROP = 0.5;
    private static final double DIALOG_HEIGHTPROP = 0.6;
    private static final int ICON_TEXT_GAP = 15;
    private static final int PLAY_VALUE = 0;
    private static final int CLOSE_VALUE = 1;
    private static int returnValue = UNKNOWN_VALUE;

    private WinDialog(final Frame parent) {
        super(parent);

    }

    /**
     * @param parent .
     * @param message .
     * @param aiCharacter .
     * @param font .
     * @return .
     */
    public static int showWinDialog(final Frame parent, final String message, final ImageIcon aiCharacter,
            final Font font) {
        final MyDialog winDialog = new WinDialog(parent);
        final JLabel lblMessage = new JLabel();
        final JLabel lblRestartMessage = new JLabel("Vuoi riniziare la partita?");
        final JButton jbClose = new JButton("no");
        final JButton jbPlay = new JButton("si");
        jbClose.addActionListener(l -> {
            returnValue = CLOSE_VALUE;
            winDialog.dispose();
        });
        jbPlay.addActionListener(l -> {
            returnValue = PLAY_VALUE;
            winDialog.dispose();
        });
        winDialog.setButtonProperties(jbClose);
        winDialog.setButtonProperties(jbPlay);
        jbClose.setFont(font);
        jbPlay.setFont(font);
        lblMessage.setFont(font);
        lblMessage.setForeground(Color.WHITE);
        lblRestartMessage.setFont(font);
        lblRestartMessage.setForeground(Color.WHITE);
        lblMessage.setText(message);
        lblMessage.setIconTextGap(ICON_TEXT_GAP);
        lblMessage.setIcon(aiCharacter);
        lblMessage.setHorizontalTextPosition(JLabel.CENTER);
        lblMessage.setVerticalTextPosition(JLabel.TOP);
        winDialog.add(lblMessage);
        winDialog.add(lblRestartMessage);
        winDialog.add(jbPlay);
        winDialog.add(jbClose);
        winDialog.setVisible(true);
        return returnValue;
    }

    @Override
    protected Dimension getDialogDimension(final Frame parent) {
        return new Dimension((int) (parent.getWidth() * DIALOG_WITDTHPROP),
                (int) (parent.getHeight() * DIALOG_HEIGHTPROP));
    }

}
