package view;

import java.awt.Image;

import javax.swing.JButton;

public class ImageScaler {
    public static void scaleButtonImage(JButton button, Image buttonIcon) {
        double width = buttonIcon.getWidth(button);
        double height = buttonIcon.getHeight(button);
        double xScale = button.getPreferredSize().getWidth() / width;
        double yScale = button.getPreferredSize().getHeight() / height;
        double Scale = Math.max(xScale, yScale); // ToFill
        Image scaled = buttonIcon.getScaledInstance((int) (Scale * width), (int) (Scale * height),
                java.awt.Image.SCALE_SMOOTH);
        button.setIcon(new javax.swing.ImageIcon(scaled));
    }
}
