package Payments;

interface Payment{
    public void pay();
}
class upi implements Payment{
    @Override
    public void pay(){
        System.out.println("Payment made through UPI");
    }
    }
    class CreditCard implements Payment{
        @Override
        public void pay() {
            System.out.println("Payment made through CreditCard");
        }
    }
   class Cash implements Payment{
       @Override
       public void pay() {
           System.out.println("Payment made through Cash");
       }
   }
public class Main {
    public static void main(String[] args) {
     Payment payment;
     payment = new upi();
     payment.pay();
     payment = new CreditCard();
     payment .pay();
     payment = new Cash();
     payment.pay();
    }
}
