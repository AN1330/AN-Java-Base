abstract class Vehicle {
    abstract void start();
}
class Bikes extends Vehicle {
    void start() {
        System.out.println("Bike started");
    }
}
class Main {
 public static void main(String[] args) {
 Vehicle v = new Bikes ();
 v.start();
    }
}
