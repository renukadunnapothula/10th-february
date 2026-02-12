public abstract class Vehicle {

    protected int vehicleId;
    protected String model;
    protected boolean isAvailable = true;

    public Vehicle(int vehicleId, String model) {
        this.vehicleId = vehicleId;
        this.model = model;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rentVehicle() {
        isAvailable = false;
    }

    public void returnVehicle() {
        isAvailable = true;
    }

    // Abstract method
    public abstract double calculateRentalPrice(int days);

    public void displayInfo() {
        System.out.println("ID: " + vehicleId + ", Model: " + model +
                ", Available: " + isAvailable);
    }
}