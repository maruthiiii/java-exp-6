package partC;

import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.util.Comparator;

public class ProductAnalytics {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 75000, "Electronics"),
            new Product("Phone", 50000, "Electronics"),
            new Product("Shirt", 1500, "Clothing"),
            new Product("Jeans", 2000, "Clothing"),
            new Product("Blender", 3000, "Home"),
            new Product("Microwave", 8000, "Home")
        );

        System.out.println("Grouped by Category:");
        Map<String, List<Product>> grouped = products.stream()
            .collect(Collectors.groupingBy(Product::getCategory));
        grouped.forEach((cat, items) -> {
            System.out.println(cat + ": " + items);
        });

        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxByCategory = products.stream()
            .collect(Collectors.groupingBy(
                Product::getCategory,
                Collectors.maxBy(Comparator.comparingDouble(Product::getPrice))
            ));
        maxByCategory.forEach((cat, prod) -> 
            System.out.println(cat + ": " + prod.orElse(null))
        );

        double avgPrice = products.stream()
            .collect(Collectors.averagingDouble(Product::getPrice));
        System.out.println("\nAverage Price of All Products: ₹" + avgPrice);
    }
}
