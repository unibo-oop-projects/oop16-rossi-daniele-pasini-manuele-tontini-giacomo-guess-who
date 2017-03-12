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
    private static final double PROPORTION = 0.90;
    private static final double MIN_SIZE_PROPORTION = 0.65;

    /**
     * @param title è il titolo della finestra
     * @param lm è il layout della finestra
     */
    public MyFrame(final String title, final LayoutManager lm) {
        super(title);
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        this.setResizable(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setPreferredSize(new Dimension((int)(screen.getWidth() * PROPORTION),(int)screen.getHeight()));
        setMinimumSize(new Dimension((int) (screen.getWidth() * MIN_SIZE_PROPORTION),
                (int) (screen.getHeight() * MIN_SIZE_PROPORTION)));
        this.getContentPane().add(new JPanel(lm));
    }

    /**
     * @return il pannello principale della finestra
     */
    public JPanel getMainPanel() {
        return (JPanel) this.getContentPane().getComponent(0);
    }

}
