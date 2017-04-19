package utilities;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

/**
 * Effettua il caricamento di varie tipologie di file a runtime incluse in .jar  .
 * 
*/
public final class ResourceLoader {

    private ResourceLoader() {

    }

    /** 
     * Ritorna un inputStream relativo al file indicato nel parametro path.
     * @param path .
     * @return .
     */
    public static InputStream load(final String path) {
       return ResourceLoader.class.getResourceAsStream(path); 
    }

    /**
     * Carica un file immagine.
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

    /**
     * Carica un file testuale e lo restituisce sotto forma di stringa.
     * @param path .
     * @return .
     */
    public static String loadFile(final String path) {
        final StringBuilder file = new StringBuilder();
        try (InputStream in = ResourceLoader.load(path);
                BufferedReader br = new BufferedReader(new InputStreamReader(in))) {

            String line;

            while ((line = br.readLine()) != null) {
                file.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file.toString();
    }
}
