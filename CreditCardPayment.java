public class CreditCardPayment implements PaymentMethod {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Credit Card Payment of ₹" + amount);
        System.out.println("Credit Card Payment Successful!");
    }
}
