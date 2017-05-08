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

import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;

import com.sun.awt.AWTUtilities;

import utilities.ResourceLoader;

/**
 * 
 *
 */
@SuppressWarnings("serial")
public abstract class MyDialog extends JDialog {
    /**
     * 
     */
    protected static final int UNKNOWN_VALUE = -1;
    private static final String IMAGE_PATH = "/images/";
    private static final double RIGIDAREA_HEIGHT_N = 0.18;
    private static final double RIGIDAREA_HEIGHT_S = 0.13;
    private static final double RIGIDAREA_WIDTH_R = 0.15;
    private static final double RIGIDAREA_WIDTH_L = 0.10;
    private static final double CONTENTPAN_WIDTH = 0.70;
    private static final double CONTENTPAN_HEIGHT = 0.68;

    private final JPanel contentPane;

    /**
     * @param parent
     *            .
     * 
     */
    public MyDialog(final Frame parent) {
        super(parent, true);
        final int dialogWidth = (int) getDialogDimension(parent).getWidth();
        final int dialogHeight = (int) getDialogDimension(parent).getHeight();
        contentPane = new JPanel();
        contentPane.setOpaque(false);
        contentPane.setPreferredSize(
                new Dimension((int) (dialogWidth * CONTENTPAN_WIDTH), (int) (dialogHeight * CONTENTPAN_HEIGHT)));
        setUndecorated(true); // remove system frame
        AWTUtilities.setWindowOpaque(this, false); // enable opacity
        final JPanel backgroundPane = new JPanel() {
            private Image image = new ImageIcon(ResourceLoader.loadImage(IMAGE_PATH + "DialogBackground.png"))
                    .getImage().getScaledInstance(dialogWidth, dialogHeight, Image.SCALE_DEFAULT);

            @Override
            public void paintComponent(final Graphics g) {
                g.drawImage(image, 0, 0, this);
            }
        };
        contentPane.setLayout(new FlowLayout());
        backgroundPane.setLayout(new BorderLayout());
        backgroundPane.add(contentPane, BorderLayout.CENTER);
        backgroundPane.add(Box.createRigidArea(new Dimension((int) (dialogWidth * RIGIDAREA_WIDTH_R), dialogHeight)),
                BorderLayout.EAST);
        backgroundPane.add(Box.createRigidArea(new Dimension((int) (dialogWidth * RIGIDAREA_WIDTH_L), dialogHeight)),
                BorderLayout.WEST);
        backgroundPane.add(Box.createRigidArea(new Dimension(dialogWidth, (int) (dialogHeight * RIGIDAREA_HEIGHT_N))),
                BorderLayout.NORTH);
        backgroundPane.add(Box.createRigidArea(new Dimension(dialogWidth, (int) (dialogHeight * RIGIDAREA_HEIGHT_S))),
                BorderLayout.SOUTH);
        this.setContentPane(backgroundPane); // dialog content is replaced by
                                             // the panel
        this.setLocation((parent.getWidth() - this.getWidth()) / 2, (parent.getHeight() - this.getHeight()) / 2);
        this.setSize(getDialogDimension(parent));
        this.setLocationRelativeTo(parent);

    }

    @Override
    public Component add(final Component component) {
        this.contentPane.add(component);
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
        btn.setForeground(Color.WHITE);
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(final java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.RED);
            }

            public void mouseExited(final java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.WHITE);
            }
        });
    }

    /**
     * @param parent
     *            .
     * @return .
     */
    protected abstract Dimension getDialogDimension(Frame parent);

}
