package view;

import java.awt.Dimension;
import java.awt.Frame;
import javax.swing.JButton;
import javax.swing.JLabel;

import utilities.FontManager;

/**
 * .
 *
 */
@SuppressWarnings("serial")
public final class MessageDialog extends MyDialog {
    private static final double DIALOG_HEIGHTPROP = 0.4;

    private static int width;

    private MessageDialog(final Frame parent) {
        super(parent);
    }

    /**
     * @param parent
     *            .
     * @param message
     *            .
     * 
     */
    public static void showMessageDialog(final Frame parent, final String message) {
        final JButton jbtnOk = new JButton("Ok");
        final JLabel jlblMessage = new JLabel(message);
        final java.awt.FontMetrics fm = jlblMessage.getFontMetrics(FontManager.getFont());
        width = fm.stringWidth(message);
        final MyDialog messageDialog = new MessageDialog(parent);
        messageDialog.setButtonProperties(jbtnOk);
        messageDialog.setLabelProperties(jlblMessage);
        jbtnOk.addActionListener(l -> {
            messageDialog.dispose();
        });
        messageDialog.add(jlblMessage);
        messageDialog.add(jbtnOk);
        messageDialog.pack();
        messageDialog.setLocationRelativeTo(parent);
        messageDialog.setVisible(true);
    }

    @Override
    protected Dimension getDialogDimension(final Frame parent) {
        return new Dimension(width + (int) (width * WIDTH_TOLLERANCE), (int) (width * DIALOG_HEIGHTPROP));
    }

}
