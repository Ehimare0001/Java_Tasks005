public class MP3Player {

    private boolean playing = false;

    public void play() {
        playing = true;
    }

    public void pause() {
        playing = false;
    }

    public void stop() {
        playing = false;
    }

    public boolean isPlaying() {
        return playing;
    }
}

