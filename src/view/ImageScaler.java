package view;

import java.awt.Image;

import javax.swing.JButton;

public class ImageScaler {
    public static void scaleButtonImage(JButton button, Image buttonIcon) {
        double Width = buttonIcon.getWidth(button);
        double Height = buttonIcon.getHeight(button);
        double xScale = button.getPreferredSize().getWidth() / Width;
        double yScale = button.getPreferredSize().getHeight() / Height;
        double Scale = Math.max(xScale, yScale); // ToFill
        Image scaled = buttonIcon.getScaledInstance((int) (Scale * Width), (int) (Scale * Height),
                java.awt.Image.SCALE_SMOOTH);
        button.setIcon(new javax.swing.ImageIcon(scaled));
    }
}
