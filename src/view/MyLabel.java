package view;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

/**
 * Rappresenta una label contenente un testo opzionale e un'immagine gestendo il
 * ridimensionamento di quest'ultima.
 *
 */
@SuppressWarnings("serial")
public class MyLabel extends JLabel {
    private static final double SCALEIMAGE_PROP = 0.65;
    private Image myimage;
    private final ImageObserver imageObserver;

    /**
     * @param icon
     *            icona della label
     */
    public MyLabel(final ImageIcon icon) {
        super();
        this.setIcon(icon);
        myimage = icon.getImage();
        this.imageObserver = icon.getImageObserver();
        this.setHorizontalTextPosition(JLabel.CENTER);
        this.setVerticalTextPosition(JLabel.TOP);
    }

    /**
     * @param image
     *            l'immagine da sovrapporre
     */
    public void addOverlayImage(final ImageIcon image) {
        ImageIcon defaultImage = new ImageIcon(myimage);
        ImageIcon img = new ImageIcon(
                image.getImage().getScaledInstance((int) (defaultImage.getIconWidth() * SCALEIMAGE_PROP),
                        (int) (defaultImage.getIconHeight() * SCALEIMAGE_PROP), Image.SCALE_DEFAULT));
        BufferedImage combined = new BufferedImage(defaultImage.getIconWidth(), defaultImage.getIconHeight(),
                BufferedImage.TYPE_INT_ARGB);
        Graphics g = combined.getGraphics();
        g.drawImage(defaultImage.getImage(), 0, 0, null);
        g.drawImage(img.getImage(), (defaultImage.getIconWidth() - img.getIconWidth()) / 2,
                (defaultImage.getIconHeight() - img.getIconHeight()) / 2, null);
        myimage = combined;
    }

    /**
     * @param g
     *            il grafico rappresentante il bottone
     */
    @Override
    public void paint(final Graphics g) {
        g.drawImage(myimage, 0, 0, this.getWidth(), this.getHeight(), imageObserver);
    }
}
