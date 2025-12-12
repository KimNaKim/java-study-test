package ex06;

class Vehicle{
    int speed;
    int heading;

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setHeading(int heading) {
        this.heading = heading;
    }
}

class Car extends Vehicle{

}

class Truck extends Vehicle{

}

public class ex01 {
    public static void main(String[] args) {
        Vehicle t = new Truck();

    }
}
