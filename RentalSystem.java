import java.util.ArrayList;

public class RentalSystem {

    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public synchronized void rentVehicleById(int id, int days) {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId() == id && v.isAvailable()) {
                v.rentVehicle();
                System.out.println("Vehicle rented. Price: ₹" +
                        v.calculateRentalPrice(days));
                return;
            }
        }
        System.out.println("Vehicle not available or invalid ID.");
    }

    public void showVehicles() {
        for (Vehicle v : vehicles) {
            v.displayInfo();
        }
    }
}
