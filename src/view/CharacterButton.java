package view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;

import javax.swing.ImageIcon;
import javax.swing.JButton;

/**
 * Rappresenta i bottoni conteneti le immagini per la selezione del personaggio.
 *
 */
@SuppressWarnings("serial")
public class CharacterButton extends JButton {
    private final static double TOLLERANCE_PROP=0.01;
    private Image image;
    private final ImageObserver imageObserver;
    private final ImageIcon overlayIcon;

    /**
     * @param imgIcon
     *            l'icona del bottone
     * @param overlayIcon
     *            l'icona da sovrapporre al bottone
     * @param containerDim
     *            la dimensione della grid di bottoni (utile per il calcolo
     *            della dimensione dell'icona)
     * @param imageNumberWidth
     *            numero di immagini per riga (utile per il calcolo della
     *            dimensione dell'icona)
     * @param imageNumberHeight
     *            numero di immagini per colonna (utile per il calcolo della
     *            dimensione dell'icona)
     */
    public CharacterButton(final ImageIcon imgIcon, final ImageIcon overlayIcon, final Dimension containerDim,
            final int imageNumberWidth, final int imageNumberHeight) {
        super();
        ImageIcon icon = getScaledIcon(imgIcon, (int) containerDim.getWidth(), (int) containerDim.getHeight(),
                imageNumberWidth, imageNumberHeight);
        image = icon.getImage();
        imageObserver = icon.getImageObserver();
        this.overlayIcon = new ImageIcon(overlayIcon.getImage().getScaledInstance(icon.getIconWidth(),
                icon.getIconHeight(), Image.SCALE_DEFAULT));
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
     * Aggiunge l'icona della croce ad un bottone quando il personaggio viene
     * eliminato.
     */
    public void addOverlayImage() {
        ImageIcon defaultImage = new ImageIcon(image);
        BufferedImage combined = new BufferedImage(defaultImage.getIconWidth(), defaultImage.getIconHeight(),
                BufferedImage.TYPE_INT_ARGB);
        Graphics g = combined.getGraphics();
        g.drawImage(defaultImage.getImage(), 0, 0, null);
        g.drawImage(overlayIcon.getImage(), 0, 0, null);
        this.image = combined;
    }

    /**
     * @param g
     *            il grafico rappresentante il bottone
     */
    public void paint(final Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, this.getWidth(), this.getHeight(), imageObserver);
    }

    private ImageIcon getScaledIcon(final ImageIcon icon, final int containerWidth, final int containerHeight,
            final int imageNumberWidth, final int imageNumberHeight) {
        int newWidth = (int) (containerWidth / imageNumberWidth - containerWidth * TOLLERANCE_PROP);
        int newHeight = (int) (containerHeight / imageNumberHeight - containerHeight * TOLLERANCE_PROP);
        Image image = icon.getImage().getScaledInstance(newWidth, newHeight, Image.SCALE_DEFAULT);
        return new ImageIcon(image);
    }

}
