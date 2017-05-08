package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;

import javax.swing.Box;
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
    public static void showMessageDialog(final Frame parent, final String message, final Font font) {
        final MyDialog messageDialog = new MessageDialog(parent);
        final JButton jbtnOk = new JButton("Ok");
        messageDialog.setButtonProperties(jbtnOk);
        final JLabel jlblMessage = new JLabel(message);
        jlblMessage.setFont(font);
        jlblMessage.setForeground(Color.WHITE);
        jbtnOk.setFont(font);
        messageDialog.add(Box.createRigidArea(new Dimension(0, (int) ((parent.getHeight() * DIALOG_HEIGHTPROP) / 2))));
        jbtnOk.addActionListener(l -> {
            messageDialog.dispose();
        });
        messageDialog.add(jlblMessage);
        messageDialog.add(jbtnOk);
        messageDialog.setVisible(true);
    }

    @Override
    protected Dimension getDialogDimension(final Frame parent) {
        return new Dimension((int) (parent.getWidth() * DIALOG_WITDTHPROP),
                (int) (parent.getHeight() * DIALOG_HEIGHTPROP));
    }

}
