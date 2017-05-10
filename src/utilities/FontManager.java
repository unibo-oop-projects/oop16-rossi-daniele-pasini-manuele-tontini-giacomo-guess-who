package utilities;

import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;

public final class FontManager {
    private static final String FONT = "/font/DoctorJekyllNF.ttf";
    private static final double FONT_PROP = 0.025;

    public static void changeFont(Component component) {
        component.setFont(getFont());
        if (component instanceof Container) {
            for (final Component child : ((Container) component).getComponents()) {
                changeFont(child);
            }
        }
    }

    public static Font getFont() {
        final double fontSize = ScreenResolution.getScreenHeight() * FONT_PROP;
        try {
            return Font.createFont(Font.TRUETYPE_FONT, ResourceLoader.load(FONT)).deriveFont((float) fontSize);
        } catch (FontFormatException | IOException ex) {
            return new Font("Times New Roman", Font.PLAIN, (int) fontSize);
        }
    }

}
