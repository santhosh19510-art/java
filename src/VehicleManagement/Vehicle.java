package VehicleManagement;

public class Vehicle {
    protected String vehiclename;

    public Vehicle(String vehiclename) {
        this.vehiclename = vehiclename;
    }

    public void startEngine() {
        System.out.println("Engine is started");
    }
}