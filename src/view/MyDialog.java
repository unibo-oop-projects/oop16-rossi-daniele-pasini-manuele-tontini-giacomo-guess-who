package view;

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
    private static final String IMAGE_PATH = "/images/";
    private static final double RIGIDAREA_HEIGHT = 0.18;

    private final JPanel contentPane;

    /**
     * @param parent
     * 
     */
    public MyDialog(final Frame parent) {
        super(parent, true);
        final int dialogWidth = (int) getDialogDimension(parent).getWidth();
        final int dialogHeight = (int) getDialogDimension(parent).getHeight();
        contentPane = new JPanel();
        contentPane.setOpaque(false);
        contentPane.setPreferredSize(new Dimension((int) (dialogWidth * 0.70), (int) (dialogHeight * 0.68)));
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
        backgroundPane.add(Box.createRigidArea(new Dimension(dialogWidth, (int) (dialogHeight * RIGIDAREA_HEIGHT))));
        backgroundPane.add(contentPane);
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

    protected static void setButtonProperties(JButton btn) {
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setForeground(Color.WHITE);
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.RED);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.WHITE);
            }
        });
    }

    protected abstract Dimension getDialogDimension(final Frame parent);

}
