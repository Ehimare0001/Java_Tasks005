public class Television {

    private boolean power = false;
    private int volume = 0;
    private boolean muted = false;

    public void turnOn() {
        power = true;
    }

    public void turnOff() {
        power = false;
    }

    public boolean isOn() {
        return power;
    }

    public void increaseVolume() {
        volume++;
    }

    public void decreaseVolume() {
        if (volume > 0) {
            volume--;
        }
    }

    public int getVolume() {
        return volume;
    }

    public void mute() {
        muted = true;
    }

    public boolean isMuted() {
        return muted;
    }
}
