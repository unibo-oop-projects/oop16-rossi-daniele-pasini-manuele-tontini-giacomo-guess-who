package utilities;

import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/***/
public final class Audio {

    static final String DEFAULT_PATH = "/audio/";

    private Audio() {

    }

    /***/
    public enum Song {
        /***/
        BUTTON_CLICK("button_click.wav");

        private final InputStream is;

        Song(final String path) {
            this.is = ResourceLoader.load(DEFAULT_PATH + path);
        }

        /**
         * 
         * @return .
         */
        public InputStream getStream() {
            return this.is;
        }
    }

    /**
     * @param song  .
     */
    public static synchronized void playSound(final Audio.Song song) {

        try {
          Clip clip = AudioSystem.getClip();
          AudioInputStream inputStream = AudioSystem.getAudioInputStream(song.getStream());
          clip.open(inputStream);
          clip.start();
        } catch (Exception e) {
          System.err.println(e.getMessage());
        }
 
    }
}
