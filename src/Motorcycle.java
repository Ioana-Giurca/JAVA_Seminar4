public class Motorcycle extends Vehicle{
    public Motorcycle() {
    }

    public Motorcycle(String brand, double speed, String id, int mileage, boolean rented) {
        super(brand, speed, id, mileage, rented);
    }

    public void Move() {
        System.out.println("The motorcycle is moving.");
    }
}
