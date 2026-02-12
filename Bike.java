public class Bike extends Vehicle {

    public Bike(int id, String model) {
        super(id, model);
    }

    @Override
    public double calculateRentalPrice(int days) {
        return days * 500; // ₹500 per day
    }
}
