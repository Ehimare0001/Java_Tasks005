import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class AirConditionTest {

    @Test
    void testTurnOn() {
        AirCondition ac = new AirCondition();
        ac.turnOn();
        assertEquals( true,ac.isOn());
    }

    @Test
    void testTurnOff() {
        AirCondition ac = new AirCondition();
        ac.turnOn();
        ac.turnOff();
        assertEquals(false, ac.isOn());
    }

    @Test
    void testIncreaseTemperature() {
        AirCondition ac = new AirCondition();
        ac.turnOn();
        double initialTemp = ac.getTemperature();
        ac.increaseTemperature();
        assertEquals(initialTemp + 1, ac.getTemperature());
    }

    @Test
    void testDecreaseTemperature() {
        AirCondition ac = new AirCondition();
        ac.turnOn();
        double initialTemp = ac.getTemperature();
        ac.decreaseTemperature();
        assertEquals(initialTemp - 1, ac.getTemperature());
    }

    @Test
    void testIncreaseTemperatureCannotGoAbove30() {
        AirCondition ac = new AirCondition();
        ac.turnOn();
        for (int index = 0; index < 11; index++) {
            ac.increaseTemperature();
        }
        assertEquals(30.0, ac.getTemperature());
    }

    @Test
    void testDecreaseTemperatureCannotGoBelow16() {
        AirCondition ac = new AirCondition();
        ac.turnOn();
        for (int index = 0; index < 11; index++) {
            ac.decreaseTemperature();
        }
        assertEquals(16.0, ac.getTemperature());

    }
}




