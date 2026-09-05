package VehicleManagement;

public class Truck extends Vehicle{
    public Truck(String vehiclename){
        super(vehiclename);
    }

    @Override
    public void startEngine() {
        System.out.println("Truck engine is strated");
    }
    public void loadGoods(){
        System.out.println("Load the Goods ");
    }
}
