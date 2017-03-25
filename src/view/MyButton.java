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

    MyButton(final String filename, final Dimension containerDim, final int imageNumberWidth,
            final int imageNumberHeight) {
        super();
        ImageIcon icon = getScaledIcon(new ImageIcon(filename), (int) containerDim.getWidth(),
                (int) containerDim.getHeight(), imageNumberWidth, imageNumberHeight);
        image = icon.getImage();
        imageObserver = icon.getImageObserver();
        setPreferredSize(new Dimension(icon.getIconWidth(), icon.getIconHeight()));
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
        super.paintComponent(g);
        g.drawImage(image, 0, 0, this.getWidth(), this.getHeight(), imageObserver);
    }

    private ImageIcon getScaledIcon(final ImageIcon icon, final int containerWidth, final int containerHeight,
            final int imageNumberWidth, final int imageNumberHeight) {
        int newWidth = containerWidth / imageNumberWidth - 4;
        int newHeight = containerHeight / imageNumberHeight - 4;
        Image image = icon.getImage().getScaledInstance(newWidth, newHeight, Image.SCALE_DEFAULT);
        return new ImageIcon(image);
    }

}
