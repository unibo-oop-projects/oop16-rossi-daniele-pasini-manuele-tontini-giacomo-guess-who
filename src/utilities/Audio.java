package utilities;

import java.io.BufferedInputStream;
import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.BooleanControl;
import javax.sound.sampled.Clip;
import javax.sound.sampled.Line;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.Mixer;

/**
 * Allow to play clips (even looped).
*/
public final class Audio {

    static final String DEFAULT_PATH = "/audio/";
    private static boolean enabled;

    private Audio() {
        enabled = true;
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
        public InputStream getStream() {
            return ResourceLoader.load(DEFAULT_PATH + path);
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
          final Clip clip = AudioSystem.getClip();
          final AudioInputStream inputStream = AudioSystem.getAudioInputStream(new BufferedInputStream(song.getStream()));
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
