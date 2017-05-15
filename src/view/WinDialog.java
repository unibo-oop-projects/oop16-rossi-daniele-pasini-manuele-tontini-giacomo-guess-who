package view;

import java.awt.Dimension;
import java.awt.Frame;
import java.util.Optional;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * .
 *
 */
@SuppressWarnings("serial")
public final class WinDialog extends MyDialog {
    private static final double DIALOG_WITDTHPROP = 0.45;
    private static final double DIALOG_HEIGHTPROP = 0.45;
    private static final double IMGWIDTH_PROP = 0.30;
    private static final double IMGHEIGHT_PROP = 0.50;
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
        final JPanel contentPane = GF.createPanel(Optional.empty());
        final BoxLayout contentPaneLayout = new BoxLayout(contentPane, BoxLayout.Y_AXIS);
        contentPane.setLayout(contentPaneLayout);
        final JLabel lblMessage = (JLabel) GF.createLabel(message);
        final MyLabel lblImage = new MyLabel(aiCharacter);
        lblImage.setPreferredSize(new Dimension((int) (winDialog.getPreferredSize().getWidth() * IMGWIDTH_PROP),
                (int) (winDialog.getPreferredSize().getHeight() * IMGHEIGHT_PROP)));
        lblImage.setAlignmentX(CENTER_ALIGNMENT);
        final JLabel lblRestartMessage = (JLabel) GF.createLabel("Vuoi iniziare un'altra partita?");
        final JButton jbClose = (JButton) GF.createButton("No");
        final JButton jbPlay = (JButton) GF.createButton("Si");
        jbClose.addActionListener(l -> {
            returnValue = CLOSE_VALUE;
            winDialog.dispose();
        });
        jbPlay.addActionListener(l -> {
            returnValue = PLAY_VALUE;
            winDialog.dispose();
        });
        contentPane.add(lblMessage);
        contentPane.add(lblImage);
        contentPane.add(lblRestartMessage);
        winDialog.add(contentPane);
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
