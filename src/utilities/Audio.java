package utilities;

import java.io.File;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;

/***/
public final class Audio {

    static final String DEFAULT_PATH = "/audio/";

    private Audio() {

    }

    /***/
    public enum Song {
        /***/
        BUTTON_CLICK("button_click.wav");

        private final File file;

        Song(final String path) {
            this.file = new File(ResourceLoader.load(DEFAULT_PATH + path));
        }

        /**
         * 
         * @return .
         */
        public File getFile() {
            return this.file;
        }
    }

    /**
     * @param song  .
     */
    public static synchronized void playSound(final Audio.Song song) {

        try {
          javax.sound.sampled.Clip clip = AudioSystem.getClip();
          AudioInputStream inputStream = AudioSystem.getAudioInputStream(song.getFile());
          clip.open(inputStream);
          clip.start();
        } catch (Exception e) {
          System.err.println(e.getMessage());
        }
 
    }
}
