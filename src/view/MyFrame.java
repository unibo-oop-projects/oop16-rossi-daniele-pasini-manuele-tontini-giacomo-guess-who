package view;

import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.LayoutManager;
import java.awt.Rectangle;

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

    /**
     * @param title
     *            è il titolo della finestra
     * @param lm
     *            è il layout della finestra
     */
    public MyFrame(final String title, final LayoutManager lm) {
        super(title);
        final Rectangle screen = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        final Dimension d = new Dimension((int) (screen.width * X_PROPORTION), (int) (screen.height * Y_PROPORTION));
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(d);
        this.setLocation((int) (screen.width - this.getWidth()) / 2, (int) (screen.height - this.getHeight()) / 2);
        System.out.println("altezza: " + screen.height + " larghezza: " + screen.width);
        this.getContentPane().add(new JPanel(lm));
    }

    /**
     * @return il pannello principale della finestra
     */
    public JPanel getMainPanel() {
        return (JPanel) this.getContentPane().getComponent(0);
    }

}
