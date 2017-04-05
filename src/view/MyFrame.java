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
    private static final double X_PROPORTION = 0.80;
    private static final double Y_PROPORTION = 0.90;

    /**
     * @param title
     *            è il titolo della finestra
     * @param lm
     *            è il layout della finestra
     */
    public MyFrame(final String title, final LayoutManager lm) {
        super(title);
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final Dimension d = new Dimension((int) (screen.getWidth() * X_PROPORTION),
                (int) (screen.getHeight() * Y_PROPORTION));
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(d);
        this.setLocation((int) (screen.getWidth() - this.getWidth()) / 2,
                (int) (screen.getHeight() - this.getHeight()) / 2);
        System.out.println("altezza: "+this.getHeight() + " larghezza: "+ this.getWidth());
        this.getContentPane().add(new JPanel(lm));
    }

    /**
     * @return il pannello principale della finestra
     */
    public JPanel getMainPanel() {
        return (JPanel) this.getContentPane().getComponent(0);
    }

}
