class PaymentGateway {
    void process() {
        System.out.println("Cash");
    }
}
class UPI extends PaymentGateway {
    void process() {
        System.out.println("via UPI");
    }
}
class Card extends PaymentGateway {
    void process() {
        System.out.println("via Card");
    }
}
public class Main6 {
    public static void main(String[] args) {
        PaymentGateway tID= new Card();
        tID.process();
    }
}
