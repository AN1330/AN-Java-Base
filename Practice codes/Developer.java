abstract class Employee {
    void company() {
        System.out.println("ABC Company");
    }
    abstract void work();
}
class Developer extends Employee {
    void work() {
        System.out.println("Writing code");
    }
}
class Main {
    public static void main(String[] args) {
        Developer d = new Developer();
        d.company();
        d.work();
    }
}
