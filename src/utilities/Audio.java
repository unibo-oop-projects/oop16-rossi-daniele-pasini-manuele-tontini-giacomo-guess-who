package utilities;

import java.io.BufferedInputStream;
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
        BACKGROUND("background.wav"), BUTTON_CLICK("button_click.wav");


        private final String path;

        Song(final String path) {
            this.path = path;
        }

        /**
         * 
         * @return .
         */
        public InputStream getStream() {
            return ResourceLoader.load(DEFAULT_PATH + path);
        }
    }

    /**
     * @param song  .
     * @param loop .
     */
    public static synchronized void playSound(final Audio.Song song, final boolean loop) {

        try {
          Clip clip = AudioSystem.getClip();
          AudioInputStream inputStream = AudioSystem.getAudioInputStream(new BufferedInputStream(song.getStream()));
          clip.open(inputStream);
          if (loop) {
              clip.loop(Clip.LOOP_CONTINUOUSLY);
          }
          clip.start();
        } catch (Exception e) {
          System.err.println(e.getMessage());
        }
    }
}
