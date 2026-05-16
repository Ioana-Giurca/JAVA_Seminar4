public class Car extends Vehicle{
    public Car() {
    }

    public Car(String brand, double speed, String id, int mileage, boolean rented) {
        super(brand, speed, id, mileage, rented);
    }

    public void Move() {
        System.out.println("The car is moving.");
    }

    @Override
    public boolean equals(Object obj)
    {
        Car car = (Car) obj;

        return this.getSpeed() == ((Car) obj).getSpeed() && this.getBrand() == ((Car) obj).getBrand();
    }
}
