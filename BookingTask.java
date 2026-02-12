public class BookingTask extends Thread {

    private Customer customer;
    private RentalSystem system;
    private int vehicleId;
    private int days;

    public BookingTask(Customer customer, RentalSystem system,
                       int vehicleId, int days) {
        this.customer = customer;
        this.system = system;
        this.vehicleId = vehicleId;
        this.days = days;
    }

    @Override
    public void run() {
        customer.rentVehicle(system, vehicleId, days);
    }
}
