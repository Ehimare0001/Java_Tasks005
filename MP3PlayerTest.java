import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class MP3PlayerTest {

    @Test
    public void testMP3PlayerIsStoppedByDefault() {
        MP3Player player = new MP3Player();

        assertFalse(player.isPlaying());
    }

    @Test
    public void testThatMP3PlayerCanPlay() {
        MP3Player player = new MP3Player();

        player.play();

        assertTrue(player.isPlaying());
    }

    @Test
    public void testThatMP3PlayerCanPause() {
        MP3Player player = new MP3Player();

        player.play();
        player.pause();

        assertFalse(player.isPlaying());
    }

    @Test
    public void testThatMP3PlayerCanStop() {
        MP3Player player = new MP3Player();

        player.play();
        player.stop();

        assertFalse(player.isPlaying());
    }

    @Test
    public void testThatMP3PlayerCanPlayAgainAfterBeingPaused() {
        MP3Player player = new MP3Player();

        player.play();
        player.pause();
        player.play();

        assertTrue(player.isPlaying());
    }
}

