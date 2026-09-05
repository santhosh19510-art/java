package VehicleManagement;
public class Main {
    public static void main(String[] args) {
        Vehicle vehicles;
        vehicles = new Bike("Bike");
        vehicles.startEngine();
        if(vehicles instanceof Bike){
            Bike bike = (Bike) vehicles;
         bike.wearHelmetReminder();}
        vehicles = new Car("Car");
        Car carss = (Car) vehicles;
        vehicles.startEngine();
        carss.openSunRoof();
        vehicles = new Truck("Truck");
        Truck truckss = (Truck) vehicles;
        vehicles.startEngine();
        truckss.loadGoods();
    }
}