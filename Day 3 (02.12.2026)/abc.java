abstract class AbcBase {
    int data = 100;
    void show() {
        System.out.println("Printing the show method");
    }
    abstract void display();
}

class dev extends AbcBase {
    @Override 
    void display() {
        System.out.println("Printing the display method");
    }
}

public class abc {
    public static void main(String[] args) {
        AbcBase z = new dev();
        z.display();
        z.show();
    }
}
