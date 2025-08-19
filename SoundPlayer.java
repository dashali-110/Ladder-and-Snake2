package ui;

import javafx.scene.media.AudioClip;

public class SoundPlayer {
    public void play(String fileName) {
        try {
            AudioClip sound = new AudioClip(getClass().getResource("/sounds/" + fileName).toString());
            sound.play();
        } catch (Exception e) {
            System.out.println("خطا در پخش صدا: " + e.getMessage());
        }
    }
}