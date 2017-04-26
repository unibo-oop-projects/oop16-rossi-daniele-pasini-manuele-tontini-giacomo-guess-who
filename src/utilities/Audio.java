package utilities;

import java.net.URL;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.BooleanControl;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.Line;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.Mixer;

/**
 * Allow to play clips (even looped).
*/
public final class Audio {

    static final String DEFAULT_PATH = "/audio/";
    private static boolean enabled = true;

    private Audio() {

    }

    /**
     * All the song that could be used in the game.
     */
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
        public URL getURL() {
            return ResourceLoader.getURL(DEFAULT_PATH + path);
        }
    }

    /**
     * Allow to play a clip.
     * @param song the song that should be played.
     * @param loop true if the song should be looped.
     */
    public static synchronized void playSound(final Audio.Song song, final boolean loop) {
        if (!enabled) {
            return;
        }
        try {
          final String osName = System.getProperty("os.name");
          System.out.println(osName);
          final Clip clip;
          final AudioInputStream inputStream = AudioSystem.getAudioInputStream(song.getURL());
          if (osName.toUpperCase().contains("WINDOWS")) {
            clip = AudioSystem.getClip();
          } else {
              AudioFormat format = inputStream.getFormat();
              DataLine.Info info = new DataLine.Info(Clip.class, format);
              clip = (Clip) AudioSystem.getLine(info);
          }
          clip.open(inputStream);
          if (loop) {
              clip.loop(Clip.LOOP_CONTINUOUSLY);
          }
          clip.start();

          clip.addLineListener(new LineListener() {

            @Override
            public void update(final LineEvent event) {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            }
          });

        } catch (Exception e) {
          System.err.println(e.getMessage());
        }
    }

    /**
     * Switch the volume of all clip (mute/unmute).
     * @param enabled true enabled, false disabled.
     */
    public static void enableSound(final boolean enabled) {
        new Thread() {
            @Override
            public void run() {
                final Mixer.Info[] infos = AudioSystem.getMixerInfo();
                for (Mixer.Info info: infos) {
                    Mixer mixer = AudioSystem.getMixer(info);
                    for (final Line line: mixer.getSourceLines()) {
                        final BooleanControl bc = (BooleanControl) line.getControl(BooleanControl.Type.MUTE);
                                if (bc != null) {
                                    bc.setValue(enabled ^ true); // true to mute the line, false to unmute
                                }
                    }
                }
            }
        }.start();
        Audio.enabled = enabled;
    }

    /**
     * @return true if the sound is currently enabled, false otherwise.
     */
    public static boolean isEnabled() {
        return Audio.enabled;
    }
}
