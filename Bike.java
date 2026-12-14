public class Bike {
    private boolean power;
    private double speed = 0;
    private int gear = 0;

    public void turnOn(){
        power = true;
    }

    public void turnOff(){
        power = false;
    }

    public boolean getPower(){
        return power;
    }

    public double getSpeed(){
        return speed;
    }

    public void setSpeed(double number){
        this.speed = number;
    }

    public void increase(){
        if(speed >= 0 && speed <= 20){
            speed += 1;
        }
        if(speed >= 21 && speed <= 30){
            speed += 2;
        }
        if(speed >= 31 && speed <= 40){
            speed += 3;
        }
        if(speed >= 41 && speed <= 50){
            speed += 4;
        }
    }

    public void decrease() {
        if (speed >= 0 && speed <= 20) {
            speed -= 1;
        }
        if (speed >= 21 && speed <= 30) {
            speed -= 2;
        }
        if (speed >= 31 && speed <= 40) {
            speed -= 3;
        }
        if (speed >= 41 && speed <= 50) {
            speed -= 4;
        }
    }

    public int getGear(){
        if(speed >= 0 && speed <= 20){
            gear = 1;
        }
        if(speed >= 21 && speed <= 30){
            gear = 2;
        }
        if(speed >= 31 && speed <= 40){
            gear = 3;
        }
        if(speed >= 41 && speed <= 50){
            gear = 4;
        }
        return gear;
    }

}

