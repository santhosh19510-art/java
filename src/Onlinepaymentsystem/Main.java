package Onlinepaymentsystem;

abstract class onlinepaymentsystem {

    protected int paymentId;
    protected int amount;

    public onlinepaymentsystem(int paymentId, int amount) {
        this.paymentId = paymentId;
        this.amount = amount;
    }

    public void displayPaymentDetails() {
        System.out.println("Amount Id is : " + amount);
        System.out.println("The payment Id is : " + paymentId);
    }

    abstract void processPayment();

}

class UPIPayment extends onlinepaymentsystem {

    public UPIPayment(int paymentId, int amount) {
        super(paymentId, amount);
    }

    public void processPayment() {
        System.out.println("Payment processed through UPI");
    }
}

class CardPayment extends onlinepaymentsystem {
    public CardPayment(int paymentId, int amount) {
        super(paymentId, amount);
    }

    public void processPayment() {
        System.out.println("Payment processed through Card");
    }

}

public class Main {
    public static void main(String[] args) {
        onlinepaymentsystem onlinesystem;
        onlinesystem = new UPIPayment(1021, 2000);
        onlinesystem.displayPaymentDetails();
        onlinesystem.processPayment();
        onlinesystem = new CardPayment(2026, 3000);
        onlinesystem.displayPaymentDetails();
        onlinesystem.processPayment();
    }
}
