package utilities;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

/***/
public final class ResourceLoader {

    private ResourceLoader() {

    }

    /** 
     * @param path .
     * @return .
     */
    public static InputStream load(final String path) {
        InputStream in = ResourceLoader.class.getResourceAsStream(path); 
        return in;
    }

    /**
     * 
     * @param path .
     * @return .
     */
    public static BufferedImage loadImage(final String path) {
        try {
            return ImageIO.read(ResourceLoader.load(path));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
