package Interface.Payments.StaticMethodinInterface;

interface Payment {

    abstract void makePayment();


    static void paymentRules() {
        System.out.println("Payment must be verified before processing");
    }

}

class UPI implements Payment {
    @Override
    public void makePayment() {
        System.out.println("Payment made through UPI");
    }
}

class CardPayment implements Payment {
    @Override
    public void makePayment() {
        System.out.println("Payment made through Card");
    }

}

public class Main {

    public static void main(String[] args) {
        Payment payment;
        payment = new UPI();
        payment.makePayment();
        payment = new CardPayment();
        payment.makePayment();
        Payment.paymentRules();
    }
}
