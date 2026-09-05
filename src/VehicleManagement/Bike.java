package VehicleManagement;

public class Bike extends Vehicle{
    public Bike(String vehiclename){
        super(vehiclename);
    }

    @Override
    public void startEngine() {
        System.out.println("Bike engine is started");
    }
    public void wearHelmetReminder(){
        System.out.println("Wear the helmet while driving bike");
    }
}
