interface Payment {
    void pay(double amount);
}

class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Processing Credit Card Payment of " + (int)amount);
    }
}

class PayPalPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Processing PayPal Payment of " + (int)amount);
    }
}

public class PaymentDriver24 {
    public static void main(String[] args) {
        Payment c1 = new CreditCardPayment();
        c1.pay(2500);

        Payment p1 = new PayPalPayment();
        p1.pay(1500);
    }
}
