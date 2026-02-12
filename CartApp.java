public class CartApp {

    public static void main(String[] args) {

        Cart cart = new Cart();

        cart.addProduct(new Electronics("Laptop", 60000));
        cart.addProduct(new Clothing("Shirt", 2000));
        cart.addProduct(new Groceries("Rice", 1500));

        System.out.println("Total Amount: " + cart.calculateTotal());

        cart.setDiscountStrategy(new PercentageDiscount(10));
        System.out.println("After 10% Discount: " + cart.getFinalAmount());

        cart.setDiscountStrategy(new FlatDiscount(2000));
        System.out.println("After Flat Discount: " + cart.getFinalAmount());
    }
}
