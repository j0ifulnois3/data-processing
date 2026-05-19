package com.pluralsight.streams;

import com.pluralsight.Product; // Import Product from parent package
import java.util.ArrayList;
import java.util.List;

public class Program {
    public static void main(String[] args) {
        List<Product> inventory = getInventory();

        // ==========================================
        // STEP 1: Name/Category search using Streams
        // ==========================================
        String searchCategory = "Electronics";
        System.out.println("--- " + searchCategory + " Inventory ---");

        // Replaced the old for loop with stream() and filter()
        List<Product> electronics = inventory.stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(searchCategory))
                .toList();

        // Print results
        electronics.forEach(System.out::println);


        // ==========================================
        // STEP 2: Average price calculation using Streams
        // ==========================================
        // Chaining map() and reduce() together to get the total sum,
        // then dividing by the list size to find the average.
        double totalValue = inventory.stream()
                .map(Product::getPrice)
                .reduce(0.0, (sum, price) -> sum + price);

        double averagePrice = totalValue / inventory.size();

        System.out.println("\nAverage Product Price: $" + String.format("%.2f", averagePrice));
    }

    // Database helper method
    private static List<Product> getInventory() {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", "Electronics", 999.99));
        products.add(new Product("Smartphone", "Electronics", 699.99));
        products.add(new Product("Headphones", "Electronics", 149.99));
        products.add(new Product("Coffee Maker", "Home", 89.99));
        products.add(new Product("Blender", "Home", 45.50));
        products.add(new Product("Desk Chair", "Furniture", 199.00));
        products.add(new Product("T-Shirt", "Clothing", 19.99));
        products.add(new Product("Jeans", "Clothing", 49.99));
        products.add(new Product("Socks", "Clothing", 9.99));
        return products;
    }
}