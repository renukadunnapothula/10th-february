import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class Inventory {

    private Map<Integer, Product> productMap = new HashMap<>();

    
    public void addProduct(Product product) {
        productMap.put(product.getId(), product);
    }


    public void updateProduct(int id, int quantity) {
        Product product = productMap.get(id);
        if (product != null) {
            product.updateStock(quantity);
        }
    }


    public void deleteProduct(int id) {
        productMap.remove(id);
    }

    
    public Product searchProduct(int id) {
        return productMap.get(id);
    }

    public List<Product> searchProduct(String name) {
        return productMap.values()
                .stream()
                .filter(p -> p.getName()
                .equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }


    public void generateStockReport() {
        System.out.println("\nStock Report:");
        productMap.values().forEach(System.out::println);
    }

    public void exportToFile(String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (Product p : productMap.values()) {
                writer.write(p.toString() + "\n");
            }
            System.out.println("Stock exported successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
