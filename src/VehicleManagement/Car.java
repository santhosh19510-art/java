package VehicleManagement;

public class Car extends Vehicle {
    public Car(String vehicename){
        super(vehicename);
    }

    @Override
    public void startEngine() {
        System.out.println("Car Engine is Started");
    }
    public void openSunRoof(){
        System.out.println("car sunroof is opened");
    }
}
