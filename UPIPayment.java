public class UPIPayment implements PaymentMethod {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing UPI Payment of ₹" + amount);
        System.out.println("UPI Payment Successful!");
    }
}