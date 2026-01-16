package Practice;

class Vehicle{
    void start(){
        System.out.println("Vehicle Start");
    }
}

class Car extends Vehicle{

    void drive(){
        System.out.println("Car drive");
    }

}

public class MainApp3 {

    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.drive();
    }

}
