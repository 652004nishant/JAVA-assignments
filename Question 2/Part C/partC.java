import java.util.*;
import java.util.stream.Collectors;

class Product {
    String name;
    double price;
    String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String toString() {
        return name + " - $" + price + " [" + category + "]";
    }
}

public class ProductStreamOperations {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 900, "Electronics"));
        products.add(new Product("Smartphone", 700, "Electronics"));
        products.add(new Product("Headphones", 150, "Electronics"));
        products.add(new Product("Shirt", 40, "Clothing"));
        products.add(new Product("Jeans", 60, "Clothing"));
        products.add(new Product("Blender", 80, "Home Appliances"));

        // Group products by category
        Map<String, List<Product>> productsByCategory = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));

        System.out.println("Products grouped by category:");
        productsByCategory.forEach((category, list) -> {
            System.out.println(category + ": " + list);
        });

        // Most expensive product in each category
        Map<String, Optional<Product>> mostExpensive = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));

        System.out.println("\nMost expensive product in each category:");
        mostExpensive.forEach((category, product) -> System.out.println(category + ": " + product.get()));

        // Average price of all products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));

        System.out.println("\nAverage price of all products: $" + avgPrice);
    }
}
