import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class TelevisionTest {

    @Test
    public void testTelevisionIsOffByDefault() {
        Television tv = new Television();

        assertFalse(tv.isOn());
    }

    @Test
    public void testTurnOn() {
        Television tv = new Television();

        tv.turnOn();

        assertTrue(tv.isOn());
    }

    @Test
    public void testTurnOff() {
        Television tv = new Television();

        tv.turnOn();
        tv.turnOff();

        assertFalse(tv.isOn());
    }

    @Test
    public void testInitialVolumeIsZero() {
        Television tv = new Television();

        assertEquals(0, tv.getVolume());
    }

    @Test
    public void testIncreaseVolume() {
        Television tv = new Television();

        tv.increaseVolume();

        assertEquals(1, tv.getVolume());
    }

    @Test
    public void testDecreaseVolume() {
        Television tv = new Television();

        tv.increaseVolume();
        tv.decreaseVolume();

        assertEquals(0, tv.getVolume());
    }

    @Test
    public void testVolumeCannotGoBelowZero() {
        Television tv = new Television();

        tv.decreaseVolume();

        assertEquals(0, tv.getVolume());
    }

    @Test
    public void testMute() {
        Television tv = new Television();

        tv.mute();

        assertTrue(tv.isMuted());
    }
}
