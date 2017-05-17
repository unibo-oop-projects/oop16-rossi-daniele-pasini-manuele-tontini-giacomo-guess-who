package utilities;

import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;

/**
 * Class to manage a custom font.
 *
 */
public final class FontManager {
    private static final String FONT = "/font/DoctorJekyllNF.ttf";
    private static final double FONT_PROP = 0.025;
    private static Font font = FontManager.loadFont();

    private FontManager() {
    }

    /**
     * This method change font to all container of the specified component.
     * 
     * @param component
     *            a component
     */
    public static void changeFont(final Component component) {
        component.setFont(getFont());
        if (component instanceof Container) {
            for (final Component child : ((Container) component).getComponents()) {
                changeFont(child);
            }
        }
    }

    /**
     * @return Load a new custom font
     */
    private static Font loadFont() {
        final double fontSize = ScreenResolution.getScreenHeight() * FONT_PROP;
        try {
            return Font.createFont(Font.TRUETYPE_FONT, ResourceLoader.load(FONT)).deriveFont((float) fontSize);
        } catch (FontFormatException | IOException ex) {
            return new Font("Times New Roman", Font.PLAIN, (int) fontSize);
        }
    }

    /**
     * @return Custom Font
     */
    public static Font getFont() {
        return font;
    }

}
