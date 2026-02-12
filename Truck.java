public class Truck extends Vehicle {

    public Truck(int id, String model) {
        super(id, model);
    }

    @Override
    public double calculateRentalPrice(int days) {
        return days * 2000; // ₹2000 per day
    }
}
