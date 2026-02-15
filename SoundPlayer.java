import javax.sound.sampled.*;
import java.io.File;

public class SoundPlayer {

    public static void playClick() {
        play("click.wav");
    }

    public static void playWin() {
        play("win.wav");
    }

    static void play(String file) {
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new File(file));
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception ignored) {}
    }
}
