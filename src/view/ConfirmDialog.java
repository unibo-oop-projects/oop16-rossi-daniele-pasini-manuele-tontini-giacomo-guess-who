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
public final class ConfirmDialog extends MyDialog {
    private static final double DIALOG_WITDTHPROP = 0.55;
    private static final double DIALOG_HEIGHTPROP = 0.3;

    private static final int YES_VALUE = 0;
    private static final int NO_VALUE = 1;

    private static int returnValue = UNKNOWN_VALUE;

    private ConfirmDialog(final Frame parent) {
        super(parent);
    }

    /**
     * @param parent .
     * @param message .
     * @param font .
     * @return .
     */
    public static int showConfirmDialog(final Frame parent, final String message, final Font font) {
        final MyDialog confDialog = new ConfirmDialog(parent);
        final JButton jbtnYes = new JButton("Si");
        final JButton jbtnNo = new JButton("No");
        confDialog.setButtonProperties(jbtnYes);
        confDialog.setButtonProperties(jbtnNo);
        final JLabel jlblMessage = new JLabel(message);
        jlblMessage.setFont(font);
        jlblMessage.setForeground(Color.WHITE);
        jbtnNo.setFont(font);
        jbtnYes.setFont(font);
        confDialog.add(Box.createRigidArea(new Dimension(0, (int) ((parent.getHeight() * DIALOG_HEIGHTPROP) / 2))));
        jbtnNo.addActionListener(l -> {
            returnValue = NO_VALUE;
            confDialog.dispose();
        });
        jbtnYes.addActionListener(l -> {
            returnValue = YES_VALUE;
            confDialog.dispose();
        });
        confDialog.add(jlblMessage);
        confDialog.add(jbtnYes);
        confDialog.add(jbtnNo);
        confDialog.setVisible(true);
        return returnValue;
    }

    @Override
    protected Dimension getDialogDimension(final Frame parent) {
        return new Dimension((int) (parent.getWidth() * DIALOG_WITDTHPROP),
                (int) (parent.getHeight() * DIALOG_HEIGHTPROP));
    }

}
