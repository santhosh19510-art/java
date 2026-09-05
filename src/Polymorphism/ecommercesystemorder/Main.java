package Polymorphism.ecommercesystemorder;

class Orders {

    // Encapsulation
    private int orderIdentifier;
    private String customerInfo;
    private double amount;

    public Orders(int orderIdentifier, String customerInfo, double amount) {
        this.orderIdentifier = orderIdentifier;
        this.customerInfo = customerInfo;
        this.amount = amount;
    }

    // Getters
    public int getOrderIdentifier() {
        return orderIdentifier;
    }

    public String getCustomerInfo() {
        return customerInfo;
    }

    public double getAmount() {
        return amount;
    }

    // Common method
    public void displayOrderData() {
        System.out.println("Order ID       : " + orderIdentifier);
        System.out.println("Customer Info  : " + customerInfo);
        System.out.println("Original Amount: " + amount);
    }

    // Runtime polymorphism
    void calculateFinalAmount() {
        System.out.println("Regular Order Final Amount: " + amount);
    }
}


// Regular Order
class RegularOrder extends Orders {

    public RegularOrder(int orderIdentifier,
                        String customerInfo,
                        double amount) {

        super(orderIdentifier, customerInfo, amount);
    }

    @Override
    void calculateFinalAmount() {

        System.out.println(
                "Regular Order Final Amount: " + getAmount()
        );
    }

    // Regular-order-specific operation
    void processStandardDelivery() {
        System.out.println("Standard delivery selected");
    }
}


// Premium Order
class PremiumMemberOrder extends Orders {

    public PremiumMemberOrder(int orderIdentifier,
                              String customerInfo,
                              double amount) {

        super(orderIdentifier, customerInfo, amount);
    }

    @Override
    void calculateFinalAmount() {

        double discount = getAmount() * 0.05;
        double finalAmount = getAmount() - discount;

        System.out.println("Premium Discount : " + discount);
        System.out.println("Premium Final Amount: " + finalAmount);
    }

    // Premium-specific operation
    void applyPremiumBenefits() {
        System.out.println("Premium member benefits applied");
    }
}


// International Order
class InternationalOrder extends Orders {

    public InternationalOrder(int orderIdentifier,
                              String customerInfo,
                              double amount) {

        super(orderIdentifier, customerInfo, amount);
    }

    @Override
    void calculateFinalAmount() {

        double internationalCharge = 2500;
        double finalAmount = getAmount() + internationalCharge;

        System.out.println("International Charge: "
                + internationalCharge);

        System.out.println("International Final Amount: "
                + finalAmount);
    }

    // International-specific operation
    void checkCustomsRequirements() {
        System.out.println("International customs requirements checked");
    }
}


public class Main {

    public static void main(String[] args) {

        // Parent reference
        Orders orders;


        // ==================================================
        // REGULAR ORDER
        // ==================================================

        orders = new RegularOrder(
                121,
                "Santhosh",
                1500
        );

        System.out.println("\n===== REGULAR ORDER =====");

        orders.displayOrderData();

        // Runtime polymorphism
        orders.calculateFinalAmount();

        // Downcasting after checking actual object
        if (orders instanceof RegularOrder) {

            RegularOrder regularOrder =
                    (RegularOrder) orders;

            regularOrder.processStandardDelivery();
        }


        // ==================================================
        // PREMIUM ORDER
        // ==================================================

        orders = new PremiumMemberOrder(
                122,
                "Santhosh",
                1500
        );

        System.out.println("\n===== PREMIUM ORDER =====");

        orders.displayOrderData();

        // Runtime polymorphism
        orders.calculateFinalAmount();

        // Check actual object
        if (orders instanceof PremiumMemberOrder) {

            PremiumMemberOrder premiumOrder =
                    (PremiumMemberOrder) orders;

            premiumOrder.applyPremiumBenefits();
        }


        // ==================================================
        // INTERNATIONAL ORDER
        // ==================================================

        orders = new InternationalOrder(
                123,
                "Santhosh",
                15000
        );

        System.out.println("\n===== INTERNATIONAL ORDER =====");

        orders.displayOrderData();

        // Runtime polymorphism
        orders.calculateFinalAmount();

        // Check actual object
        if (orders instanceof InternationalOrder) {

            InternationalOrder internationalOrder =
                    (InternationalOrder) orders;

            internationalOrder.checkCustomsRequirements();
        }
    }
}