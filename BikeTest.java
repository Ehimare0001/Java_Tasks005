import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BikeTest {

    @Test
    public void testThatByDefaultBikeIsOffITurnItOnItIsOn(){
        Bike bike = new Bike();
        assertEquals(false, bike.getPower());

        bike.turnOn();
        assertEquals(true, bike.getPower());
    }

    @Test
    public void testThatBikeIsOnITurnItOffItIsOff(){
        Bike bike = new Bike();
        bike.turnOn();
        bike.turnOff();
        assertFalse(bike.getPower());

    }
    @Test
    public void testThatBikeIsOnGearOneItAcceleratesInIncrementOf1(){
        Bike bike = new Bike();
        bike.setSpeed(15);

        bike.increase();
        assertEquals(16, bike.getSpeed());
    }

    @Test
    public void testThatBikeIsOnGearTwoItAcceleratesInIncrementOf2(){
        Bike bike = new Bike();
        bike.setSpeed(24);

        bike.increase();
        assertEquals(26, bike.getSpeed());
    }

    @Test
    public void testThatBikeIsOnGearThreeItAcceleratesInIncrementOf3(){
        Bike bike = new Bike();
        bike.setSpeed(35);

        bike.increase();
        assertEquals(38, bike.getSpeed());
    }

    @Test
    public void testThatBikeIsOnGearFourItAcceleratesInIncrementOf4(){
        Bike bike = new Bike();
        bike.setSpeed(44);

        bike.increase();
        assertEquals(48, bike.getSpeed());
    }

    @Test
    public void testThatBikeIsOnGearOneItDeceleratesInDecrementOf1(){
        Bike bike = new Bike();
        bike.setSpeed(15);

        bike.decrease();
        assertEquals(14, bike.getSpeed());
    }

    @Test
    public void testThatBikeIsOnGearTwoItDeceleratesInDecrementOf2(){
        Bike bike = new Bike();
        bike.setSpeed(24);

        bike.decrease();
        assertEquals(22, bike.getSpeed());
    }

    @Test
    public void testThatBikeIsOnGearThreeItDeceleratesInDecrementOf3(){
        Bike bike = new Bike();
        bike.setSpeed(35);

        bike.decrease();
        assertEquals(32, bike.getSpeed());
    }

    @Test
    public void testThatBikeIsOnGearFourItDeceleratesInDecrementOf4(){
        Bike bike = new Bike();
        bike.setSpeed(44);

        bike.decrease();
        assertEquals(40, bike.getSpeed());
    }

    @Test
    public void testThatSpeedIsInTheRangeOfOTo20ToGetGear(){
        Bike bike = new Bike();

        bike.setSpeed(10);
        assertEquals(1, bike.getGear());

    }

    @Test
    public void testThatSpeedIsInTheRangeOf21To30ToGetGear(){
        Bike bike = new Bike();

        bike.setSpeed(25);
        assertEquals(2, bike.getGear());

    }

    @Test
    public void testThatSpeedIsInTheRangeOf31To40ToGetGear(){
        Bike bike = new Bike();

        bike.setSpeed(35);
        assertEquals(3, bike.getGear());

    }

    @Test
    public void testThatSpeedIsInTheRangeOf41AndAboveToGetGear(){
        Bike bike = new Bike();

        bike.setSpeed(45);
        assertEquals(4, bike.getGear());

    }
}

