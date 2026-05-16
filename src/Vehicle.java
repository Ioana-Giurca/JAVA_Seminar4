public abstract class Vehicle {
    private String brand;
    private double speed;

    private String id;
    private int mileage;
    private boolean rented;

    public Vehicle() {
        this.brand = "N/A";
        this.speed = 0;
        this.id = "N/A";
        this.mileage = 0;
        this.rented = false;
    }

    public Vehicle(String brand, double speed, String id, int mileage, boolean rented) {
        this.brand = brand;
        this.speed = speed;
        this.id = id;
        this.mileage = mileage;
        this.rented = rented;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public abstract void Move();


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public boolean isRented() {
        return rented;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }

    public void rent() throws Exception {
        if (rented)
            throw new Exception("Vehiculul este inchiriat!");
    }

    public void returnVehicle(int drivenKm) throws Exception {
        if (!rented)
            throw new Exception("Vehiculul nu este inchiriat! Nu se poate returna!");
        else if (drivenKm <= 0)
            throw new Exception("Numarul de kilometri condusi nu este valid!");
        else {
            mileage += drivenKm;
            rented = false;
        }
    }
}
