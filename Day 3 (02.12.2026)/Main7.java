class Bank_Acc {
    private int ac_bal= 000000;

    int cardholder() {
        return ac_bal;
    }
}

public class Main7 {
    public static void main(String[] args) {
        Bank_Acc ab = new Bank_Acc();
        System.out.println(ab.cardholder());
    }
}


