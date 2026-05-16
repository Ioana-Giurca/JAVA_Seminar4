public class Truck extends Vehicle{
    public Truck() {
    }

    public Truck(String brand, double speed, String id, int mileage, boolean rented) {
        super(brand, speed, id, mileage, rented);
    }


    public void Move(){
        System.out.println("The truck is moving.");
    }
}
