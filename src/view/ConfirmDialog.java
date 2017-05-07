package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;

@SuppressWarnings("serial")
public class ConfirmDialog extends MyDialog {
    private static final double DIALOG_WITDTHPROP = 0.4;
    private static final double DIALOG_HEIGHTPROP = 0.3;

    private final JButton jbtnYes;
    private final JButton jbtnNo;

    public ConfirmDialog(Frame parent, String message, Font font) {
        super(parent);
        final JLabel jlblMessage = new JLabel(message);
        jbtnYes = new JButton("Si");
        jbtnNo = new JButton("No");
        setButtonProperties(jbtnYes);
        setButtonProperties(jbtnNo);
        jlblMessage.setFont(font);
        jbtnYes.setFont(font);
        jbtnNo.setFont(font);
        jlblMessage.setForeground(Color.WHITE);
        this.add(Box.createRigidArea(new Dimension(0, (int)((parent.getHeight()*DIALOG_HEIGHTPROP)/2))));
        this.add(jlblMessage);
        this.add(jbtnYes);
        this.add(jbtnNo);
    }

    public JButton getYesButton() {
        return jbtnYes;
    }

    public JButton getNoButton() {
        return jbtnNo;
    }

    @Override
    protected Dimension getDialogDimension(Frame parent) {
        return new Dimension((int) (parent.getWidth() * DIALOG_WITDTHPROP),
                (int) (parent.getHeight() * DIALOG_HEIGHTPROP));
    }

}
