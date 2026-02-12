public class PaymentFactory {

    public static PaymentMethod getPaymentMethod(String type) {

        switch (type.toLowerCase()) {
            case "upi":
                return new UPIPayment();
            case "creditcard":
                return new CreditCardPayment();
            case "netbanking":
                return new NetBankingPayment();
            default:
                throw new IllegalArgumentException("Invalid Payment Type");
        }
    }
}
