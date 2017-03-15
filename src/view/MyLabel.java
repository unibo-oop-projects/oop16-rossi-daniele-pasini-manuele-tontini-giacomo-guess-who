package view;

import java.awt.Graphics;
import java.awt.Image;
import java.util.Optional;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class MyLabel extends JLabel {
    private Image myimage; 
    private Optional<String> text;
    public MyLabel(Optional<String> text,ImageIcon icon){
        super();
        if(text.isPresent()){
        this.setText(text.get());
        }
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
       if(text.isPresent()) {
           g.drawString(text.get(), 0, 10);
       }
       g.drawImage(myimage, 0,15, this.getWidth(), this.getHeight(), null);
    }
}
