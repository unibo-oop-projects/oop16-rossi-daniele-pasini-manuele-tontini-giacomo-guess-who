package view;

import java.awt.Graphics;
import java.awt.Image;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class MyLabel extends JLabel {
    private Image myimage; 
    private String text;
    public MyLabel(String text,ImageIcon icon){
        super(text);
        this.text=text;
        this.setIcon(icon);
        this.setHorizontalTextPosition(JLabel.CENTER);
        this.setVerticalTextPosition(JLabel.TOP);
    }

    public void setIcon(ImageIcon icon) {
        super.setIcon(icon);
        myimage=icon.getImage();
    }

   @Override
    public void paint(Graphics g){
       g.drawString(text, 0, 10);
       g.drawImage(myimage, 0,15, this.getWidth(), this.getHeight(), null);
    }
}
