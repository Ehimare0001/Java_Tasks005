public class AirCondition {
    private boolean isOn;
    private double temperature = 26.0;

    public void turnOn() {

        isOn = true;
    }

    public void turnOff() {

        isOn = false;
    }

    public boolean isOn() {

        return isOn;
    }

    public void increaseTemperature() {

        if (temperature < 30) {
            temperature++;
        }
    }
    public void decreaseTemperature() {

        if (temperature > 16) {
            temperature--;
        }
    }
    public double getTemperature() {
        return temperature;
    }


}

