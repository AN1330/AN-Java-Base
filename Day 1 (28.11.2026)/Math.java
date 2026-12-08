public class Math {
    protected int data = 100;
    void formule() {
        System.out.println("(a+b)^2 = a^2 + 2ab + b^2");
    }

    public static void main(String[] args) {
         chemistry c = new chemistry();
        c.formule();
        System.out.println(c.data);
    }
}
class chemistry extends Math { 

}
