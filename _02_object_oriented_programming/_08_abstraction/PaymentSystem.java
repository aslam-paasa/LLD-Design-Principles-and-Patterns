abstract class Payment {
    abstract void pay(double amount);
}

class UPI extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}

class Cards extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Card");
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        Payment payment1 = new UPI();
        Payment payment2 = new Card();

        payment1.pay(1000);
        payment2.pay(2000);

    }
}
