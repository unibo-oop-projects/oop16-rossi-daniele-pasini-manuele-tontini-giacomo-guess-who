package view;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import javax.swing.JButton;
import javax.swing.JLabel;

/**
 * .
 *
 */
@SuppressWarnings("serial")
public final class MessageDialog extends MyDialog {
    private static final double DIALOG_WITDTHPROP = 0.50;
    private static final double DIALOG_HEIGHTPROP = 0.4;

    private MessageDialog(final Frame parent) {
        super(parent);
    }

    /**
     * @param parent
     * @param message
     * @param font
     */
    public static void showMessageDialog(final Frame parent, final String message) {
        final MyDialog messageDialog = new MessageDialog(parent);
        final JButton jbtnOk = new JButton("Ok");
        final JLabel jlblMessage = new JLabel(message);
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
        return new Dimension((int) (parent.getWidth() * DIALOG_WITDTHPROP),
                (int) (parent.getHeight() * DIALOG_HEIGHTPROP));
    }

}
