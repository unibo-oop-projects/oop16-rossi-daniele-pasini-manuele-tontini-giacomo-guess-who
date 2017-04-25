package utilities;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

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
     * Ritorna l'URL relativo al file indicato nel parametro path.
     * @param path .
     * @return .
     */
    public static URL getURL(final String path) {
       return ResourceLoader.class.getResource(path); 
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

    /**
     * List all files within path.
     * @param path the path tha should be scanned
     * @return the list of resources
     */
    public static List<String> listResourceFiles(final String path) {
        List<String> filenames = new ArrayList<>();
        try {
            final File jarFile = new File(ResourceLoader.class.getProtectionDomain().getCodeSource().getLocation().getPath());
            System.out.println("satana" + jarFile.getPath());
            if (jarFile.isFile()) { // Sei dentro il JAR
                JarFile jar =  new JarFile(jarFile);
                final Enumeration<JarEntry> entries = jar.entries();
                while (entries.hasMoreElements()) {
                    final String name = entries.nextElement().getName();
                            filenames.add(name);
                }
                jar.close();
            } else { // Sei nell'IDE
                filenames.addAll(Arrays.asList(ResourceLoader.loadFile(path).split("\n")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return filenames;
    }

}
