public class Vehicle {
    void start() {
        System.out.println("Vehicle starts");
    }
}
class Bike extends Vehicle {
    void ride() {
        System.out.println("Bike is riding");
    }
}
class Main {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.start();
        Bike b = new Bike();
        b.ride();
    }
}
