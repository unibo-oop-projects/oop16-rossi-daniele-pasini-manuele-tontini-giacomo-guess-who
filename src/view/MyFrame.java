package view;

import java.awt.Dimension;
import java.awt.LayoutManager;
import java.awt.Toolkit;

import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Rappresenta la finestra pricipale.
 *
 */
public class MyFrame extends JFrame {

    private static final long serialVersionUID = -1947466585058197323L;
    private static final double PROPORTION = 0.80;

    /**
     * @param title
     *            è il titolo della finestra
     * @param lm
     *            è il layout della finestra
     */
    public MyFrame(final String title, final LayoutManager lm) {
        super(title);
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        setResizable(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize((int) (screen.getWidth() * PROPORTION), (int) (screen.getHeight() * PROPORTION));
        this.setMinimumSize(
                new Dimension((int) (screen.getWidth() * PROPORTION), (int) (screen.getHeight() * PROPORTION)));
        this.getContentPane().add(new JPanel(lm));
    }

    /**
     * @return il pannello principale della finestra
     */
    public JPanel getMainPanel() {
        return (JPanel) this.getContentPane().getComponent(0);
    }

}
