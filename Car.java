public class Car extends Vehicle {

    public Car(int id, String model) {
        super(id, model);
    }

    @Override
    public double calculateRentalPrice(int days) {
        return days * 1000; // ₹1000 per day
    }
}
