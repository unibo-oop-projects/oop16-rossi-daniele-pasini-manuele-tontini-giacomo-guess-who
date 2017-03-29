package view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;

/**
 * Rappresenta i bottoni conteneti le immagini per la selezione del personaggio.
 *
 */
@SuppressWarnings("serial")
public class MyButton extends JButton {
    private Image image;
    private final ImageObserver imageObserver;

    MyButton(final ImageIcon imgIcon, final Dimension containerDim, final int imageNumberWidth,
            final int imageNumberHeight) {
        super();
        ImageIcon icon = getScaledIcon(imgIcon, (int) containerDim.getWidth(),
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

    public void addOverlayImage(final ImageIcon overlayIcon) {
        ImageIcon defaultImage = new ImageIcon(image);
        int w = Math.max(defaultImage.getIconWidth(), overlayIcon.getIconWidth());
        int h = Math.max(defaultImage.getIconHeight(), overlayIcon.getIconHeight());
        BufferedImage combined = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics g = combined.getGraphics();
        g.drawImage(defaultImage.getImage(), 0, 0, null);
        g.drawImage(overlayIcon.getImage(), 0, 0, null);
        this.image = combined;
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
