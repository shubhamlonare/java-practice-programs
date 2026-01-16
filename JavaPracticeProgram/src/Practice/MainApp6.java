package Practice;

abstract class Vehicles{
    int no_of_tyres;

    void vehicledetail(){
        System.out.println("no of tyres " + no_of_tyres);
    }

    abstract void start();
}

class Cars extends Vehicles{
    @Override
    void start() {
        no_of_tyres = 4;
        System.out.println("Car started");
    }
}

class Bikes extends Vehicles{
    @Override
    void start() {
        no_of_tyres = 2;
        System.out.println("Bike started");
    }
}

public class MainApp6 {
    public static void main(String[] args) {
        Vehicles v1 = new Cars();
        v1.start();
        v1.vehicledetail();

        Vehicles v2 = new Bikes();
        v2.start();
        v2.vehicledetail();

    }
}
