import java.util.ArrayList;
import java.util.List;

public class Cart {

    private List<Product> products = new ArrayList<>();
    private DiscountStrategy discountStrategy;

    public void addProduct(Product product) {
        products.add(product);
    }


    public double calculateTotal() {
        return products.stream()
                       .mapToDouble(Product::getPrice)
                       .sum();
    }

    public void setDiscountStrategy(DiscountStrategy strategy) {
        this.discountStrategy = strategy;
    }

    public double getFinalAmount() {
        double total = calculateTotal();
        if (discountStrategy != null) {
            return discountStrategy.applyDiscount(total);
        }
        return total;
    }
}
