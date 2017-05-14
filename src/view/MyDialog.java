package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.sun.awt.AWTUtilities;

import utilities.ResourceLoader;

/**
 * 
 *
 */
@SuppressWarnings("serial")
public abstract class MyDialog extends JDialog {
    private static final double BTNPAN_HEIGHTPROP = 0.30;
    private static final double MINWIDTH_PROP = 0.3;
    /**
     * 
     */
    protected static final double WIDTH_TOLLERANCE = 0.3;
    /**
     * 
     */
    protected static final double DIALOG_HEIGHTPROP = 0.5;
    /**
     * 
     */
    protected static final int UNKNOWN_VALUE = -1;
    private static final String IMAGE_PATH = "/images/";

    private final JPanel messagePane;
    private final JPanel buttonsPane;

    /**
     * @param parent
     *            .
     * 
     */
    public MyDialog(final Frame parent) {
        super(parent, true);
        final int dialogWidth;
        final int dialogHeight;
        if ((int) getDialogDimension(parent).getWidth() < parent.getWidth() * MINWIDTH_PROP) {
            dialogWidth = (int) (parent.getWidth() * MINWIDTH_PROP);
            dialogHeight = (int) (dialogWidth * DIALOG_HEIGHTPROP);
        } else {
            dialogWidth = (int) getDialogDimension(parent).getWidth();
            dialogHeight = (int) getDialogDimension(parent).getHeight();
        }
        final FlowLayout btnPaneLayout = new FlowLayout();
        final BoxLayout messagePaneLayout;
        btnPaneLayout.setAlignment(FlowLayout.RIGHT);
        buttonsPane = new JPanel(btnPaneLayout);
        messagePane = new JPanel();
        messagePaneLayout = new BoxLayout(messagePane, BoxLayout.Y_AXIS);
        messagePane.setLayout(messagePaneLayout);
        buttonsPane.setOpaque(false);
        messagePane.setOpaque(false);
        buttonsPane.setPreferredSize(new Dimension(dialogWidth, (int) (dialogHeight * BTNPAN_HEIGHTPROP)));
        setUndecorated(true); // remove system frame
        AWTUtilities.setWindowOpaque(this, false); // enable opacity
        final JPanel backgroundPane = new JPanel() {
            private Image image = new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "DialogBackground.png"))
                    .getImage();

            @Override
            public void paintComponent(final Graphics g) {
                g.drawImage(image, 0, 0, dialogWidth, dialogHeight, this);
            }
        };
        backgroundPane.setLayout(new BorderLayout());
        backgroundPane.add(messagePane, BorderLayout.CENTER);
        backgroundPane.add(buttonsPane, BorderLayout.SOUTH);
        this.setPreferredSize(new Dimension(dialogWidth, dialogHeight));
        this.setContentPane(backgroundPane); // dialog content is replaced by
        // the panel

    }

    @Override
    public Component add(final Component component) {
        if (component instanceof JButton) {
            this.buttonsPane.add(component);
        } else {
            this.messagePane.add(component);
        }
        return component;

    }

    /**
     * @param btn
     *            .
     */
    protected void setButtonProperties(final JButton btn) {
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setFont(utilities.FontManager.getFont());
        btn.setForeground(Color.WHITE);
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(final java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.BLACK);
            }

            public void mouseExited(final java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.WHITE);
            }
        });
    }

    /**
     * @param lbl .
     */
    protected void setLabelProperties(final JLabel lbl) {
        lbl.setFont(utilities.FontManager.getFont());
        lbl.setForeground(Color.WHITE);
        lbl.setAlignmentX(CENTER_ALIGNMENT);
    }

    /**
     * @param parent
     *            .
     * @return .
     */
    protected abstract Dimension getDialogDimension(Frame parent);

}
