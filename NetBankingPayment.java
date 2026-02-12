public class NetBankingPayment implements PaymentMethod {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Net Banking Payment of ₹" + amount);
        System.out.println("Net Banking Payment Successful!");
    }
}
