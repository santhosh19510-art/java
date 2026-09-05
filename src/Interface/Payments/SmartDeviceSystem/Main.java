package Interface.Payments.SmartDeviceSystem;
interface Connectable {

    // Interface variables
    String NETWORK_NAME = "SmartHome WiFi";
    int MAX_DEVICES = 10;

    // Abstract method
    void connect();

    // Default method
    default void showConnectionStatus() {

        // Calling private method
        validateConnection();

        System.out.println("Device connection is active");
    }

    // Static method
    static void showNetworkRules() {

        System.out.println("Network connection must be secure");
    }

    // Private method
    private void validateConnection() {

        System.out.println("Connection validated");
    }
}


interface Controllable {

    void turnOn();

    void turnOff();
}


interface Rechargeable {

    void charge();
}


class SmartPhone implements Connectable, Controllable, Rechargeable {

    @Override
    public void connect() {
        System.out.println("SmartPhone connected");
    }

    @Override
    public void turnOn() {
        System.out.println("SmartPhone turned ON");
    }

    @Override
    public void turnOff() {
        System.out.println("SmartPhone turned OFF");
    }

    @Override
    public void charge() {
        System.out.println("SmartPhone charging");
    }
}


class SmartTv implements Connectable, Controllable {

    @Override
    public void connect() {
        System.out.println("SmartTV connected");
    }

    @Override
    public void turnOn() {
        System.out.println("SmartTV turned ON");
    }

    @Override
    public void turnOff() {
        System.out.println("SmartTV turned OFF");
    }

    // Overriding the default method
    @Override
    public void showConnectionStatus() {
        System.out.println("SmartTV connection is excellent");
    }
}


public class Main {

    public static void main(String[] args) {

        // =================================
        // Interface references
        // =================================

        Connectable connectable;
        Controllable controllable;
        Rechargeable rechargeable;


        // =================================
        // Interface variables
        // =================================

        System.out.println("Network Name: " + Connectable.NETWORK_NAME);
        System.out.println("Maximum Devices: " + Connectable.MAX_DEVICES);

        System.out.println();


        // =================================
        // SmartPhone
        // =================================

        SmartPhone phone = new SmartPhone();

        // Same SmartPhone object
        // through three different interface references

        connectable = phone;
        controllable = phone;
        rechargeable = phone;


        // Connectable methods
        connectable.connect();
        connectable.showConnectionStatus();

        System.out.println();


        // Controllable methods
        controllable.turnOn();
        controllable.turnOff();

        System.out.println();


        // Rechargeable method
        rechargeable.charge();

        System.out.println();


        // =================================
        // SmartTV
        // =================================

        SmartTv tv = new SmartTv();

        connectable = tv;
        controllable = tv;


        // Connectable
        connectable.connect();
        connectable.showConnectionStatus();

        System.out.println();


        // Controllable
        controllable.turnOn();
        controllable.turnOff();

        System.out.println();


        // =================================
        // Static interface method
        // =================================

        Connectable.showNetworkRules();
    }
}