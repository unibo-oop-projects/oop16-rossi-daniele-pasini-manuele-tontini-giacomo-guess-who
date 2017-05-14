package view;

import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

/**
 * .
 *
 */
@SuppressWarnings("serial")
public final class WinDialog extends MyDialog {
    private static final double DIALOG_WITDTHPROP = 0.45;
    private static final double DIALOG_HEIGHTPROP = 0.45;
    private static final int PLAY_VALUE = 0;
    private static final int CLOSE_VALUE = 1;
    private static int returnValue = UNKNOWN_VALUE;

    private WinDialog(final Frame parent) {
        super(parent);

    }

    /**
     * @param parent
     *            .
     * 
     * @param message
     *            .
     * 
     * @param aiCharacter
     *            .
     * 
     * @return .
     */
    public static int showWinDialog(final Frame parent, final String message, final ImageIcon aiCharacter) {
        final MyDialog winDialog = new WinDialog(parent);
        final JLabel lblMessage = new JLabel(message);
        final JLabel lblImage = new JLabel(new ImageIcon(aiCharacter.getImage().getScaledInstance(
                (int) (winDialog.getPreferredSize().getWidth() * 0.30), (int) (winDialog.getPreferredSize().getHeight() * 0.50), Image.SCALE_DEFAULT)));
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
        winDialog.setLabelProperties(lblMessage);
        winDialog.setLabelProperties(lblRestartMessage);
        winDialog.setLabelProperties(lblImage);
        winDialog.add(lblMessage);
        winDialog.add(lblImage);
        winDialog.add(lblRestartMessage);
        winDialog.add(jbPlay);
        winDialog.add(jbClose);
        winDialog.pack();
        winDialog.setLocationRelativeTo(parent);
        winDialog.setVisible(true);
        return returnValue;
    }

    @Override
    protected Dimension getDialogDimension(final Frame parent) {
        return new Dimension((int) (parent.getWidth() * DIALOG_WITDTHPROP),
                (int) (parent.getHeight() * DIALOG_HEIGHTPROP));
    }

}
