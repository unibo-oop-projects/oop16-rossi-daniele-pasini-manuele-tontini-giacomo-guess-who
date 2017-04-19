package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.LayoutManager;
import java.awt.Rectangle;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Rappresenta la finestra pricipale.
 *
 */
public class MyFrame extends JFrame {

    private static final long serialVersionUID = -1947466585058197323L;
    private static final double X_PROPORTION = 0.8;
    private static final double Y_PROPORTION = 0.9;

    private final Rectangle screen;

    /**
     * @param title
     *            è il titolo della finestra
     * @param lm
     *            è il layout della finestra
     * @param background
     * 
     */

    public MyFrame(final String title, final ImageIcon background, final LayoutManager lm) {
        super(title);
        screen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        final Dimension d = new Dimension((int) (screen.width * X_PROPORTION), (int) (screen.height * Y_PROPORTION));
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(d);
        JPanel bgPanel = new JPanel() {
            Image image = background.getImage();

            @Override
            public void paintComponent(Graphics g) {
                g.drawImage(image, 0, 0, this);
            }
        };
        bgPanel.setLayout(lm);
        this.setContentPane(bgPanel);
    }

    /**
     * @return il pannello principale della finestra
     */
    public JPanel getMainPanel() {
        return (JPanel) this.getContentPane();
    }
}
