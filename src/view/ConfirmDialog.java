package view;

import java.awt.Dimension;
import java.awt.Frame;
import javax.swing.JButton;
import javax.swing.JLabel;

import com.sun.javafx.tk.FontMetrics;

import utilities.FontManager;

/**
 * .
 *
 */
@SuppressWarnings("serial")
public final class ConfirmDialog extends MyDialog {
    private static final double DIALOG_HEIGHTPROP = 0.3;

    private static final int YES_VALUE = 0;
    private static final int NO_VALUE = 1;

    private static int returnValue = UNKNOWN_VALUE;
    private static int width;

    private ConfirmDialog(final Frame parent) {
        super(parent);
    }

    /**
     * @param parent
     *            .
     * @param message
     *            .
     * @param font
     *            .
     * @return .
     */
    public static int showConfirmDialog(final Frame parent, final String message) {
        final JButton jbtnYes = new JButton("Si");
        final JButton jbtnNo = new JButton("No");
        final JLabel jlblMessage = new JLabel(message);
        final java.awt.FontMetrics fm = jlblMessage.getFontMetrics(FontManager.getFont());
        width = fm.stringWidth(message);
        final MyDialog confDialog = new ConfirmDialog(parent);
        confDialog.setButtonProperties(jbtnYes);
        confDialog.setButtonProperties(jbtnNo);
        confDialog.setLabelProperties(jlblMessage);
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
        confDialog.pack();
        confDialog.setLocationRelativeTo(parent);
        confDialog.setVisible(true);
        return returnValue;
    }

    @Override
    protected Dimension getDialogDimension(final Frame parent) {
        return new Dimension(width, (int) (parent.getHeight() * DIALOG_HEIGHTPROP));
    }

}
