public class Customer {

    private String name;

    public Customer(String name) {
        this.name = name;
    }

    public void rentVehicle(RentalSystem system, int vehicleId, int days) {
        System.out.println(name + " is trying to rent vehicle " + vehicleId);
        system.rentVehicleById(vehicleId, days);
    }
}
