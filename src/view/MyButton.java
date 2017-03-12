package view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;

import javax.swing.ImageIcon;
import javax.swing.JButton;

/**
 * Rappresenta i bottoni conteneti le immagini per la selezione del personaggio.
 *
 */
public class MyButton extends JButton {
    private static final long serialVersionUID = 1L;
    private final Image image;
    private final ImageObserver imageObserver;

    MyButton(final String filename) {
        super();
        ImageIcon icon = new ImageIcon(filename);
        image = icon.getImage();
        imageObserver = icon.getImageObserver();
        setBorderPainted(false);
        setOpaque(false);
        setContentAreaFilled(false);
    }

    /**
     * @return l'immagine contenuta nel bottone
     */
    public Image getImage() {
        return this.image;
    }

    /**
     * @param g 
     */
    public void paint(final Graphics g) {
        super.paint(g);
        g.drawImage(image, 0, 0, this.getWidth(), this.getHeight(), imageObserver);
    }
    
    public Dimension getDimension(){
        return new Dimension(this.getPreferredSize());
    }

}
