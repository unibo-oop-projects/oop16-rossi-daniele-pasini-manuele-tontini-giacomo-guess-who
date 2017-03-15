package view;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.ImageObserver;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class MyLabel extends JLabel {
    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private Image myimage;
    private final ImageObserver imageObserver;
    private Optional<String> text;

    public MyLabel(Optional<String> text, ImageIcon icon) {
        super();
        if (text.isPresent()) {
            this.setText(text.get());
        }
        this.text = text;
        this.setIcon(icon);
        myimage = icon.getImage();
        this.imageObserver = icon.getImageObserver();
        this.setHorizontalTextPosition(JLabel.CENTER);
        this.setVerticalTextPosition(JLabel.TOP);
    }

    public void setIcon(ImageIcon icon) {
        super.setIcon(icon);
        myimage = icon.getImage();
    }

    @Override
    public void paint(Graphics g) {
        if (text.isPresent()) {
            g.drawString(text.get(), 0, 10);
            g.drawImage(myimage, 0, 15, this.getWidth(), this.getHeight(), null);
        } else {
            g.drawImage(myimage, 0, 0, this.getWidth(), this.getHeight(), imageObserver);
        }

    }
}
