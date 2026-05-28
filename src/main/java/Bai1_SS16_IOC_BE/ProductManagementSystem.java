package Bai1_SS16_IOC_BE;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ProductManagementSystem {
    private static Map<Integer, Product> productMap = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = -1;

        while (choice != 0) {
            System.out.println("Product Management System");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Filter Products (Price > 100)");
            System.out.println("6. Total Value of Products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    editProduct();
                    break;
                case 3:
                    deleteProduct();
                    break;
                case 4:
                    displayProducts();
                    break;
                case 5:
                    filterProducts();
                    break;
                case 6:
                    totalValueOfProducts();
                    break;
                case 0:
                    // Exit
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void addProduct() {
        try {
            System.out.print("Enter Product ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (productMap.containsKey(id)) {
                System.out.println("Product ID already exists!");
                return;
            }

            System.out.print("Enter Product Name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Enter Product Price: ");
            double price = Double.parseDouble(scanner.nextLine().trim());

            productMap.put(id, new Product(id, name, price));
            System.out.println("Product added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format!");
        }
    }

    private static void editProduct() {
        try {
            System.out.print("Enter Product ID to edit: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (!productMap.containsKey(id)) {
                System.out.println("Product not found.");
                return;
            }

            System.out.print("Enter new Product Name: ");
            String newName = scanner.nextLine().trim();

            System.out.print("Enter new Product Price: ");
            double newPrice = Double.parseDouble(scanner.nextLine().trim());

            Product product = productMap.get(id);
            product.setName(newName);
            product.setPrice(newPrice);

            System.out.println("Product updated successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format!");
        }
    }

    private static void deleteProduct() {
        try {
            System.out.print("Enter Product ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (productMap.remove(id) != null) {
                System.out.println("Product deleted successfully.");
            } else {
                System.out.println("Product not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format!");
        }
    }

    private static void displayProducts() {
        if (productMap.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        for (Product product : productMap.values()) {
            System.out.println(product);
        }
    }

    private static void filterProducts() {
        System.out.println("Products with price greater than 100:");
        productMap.values().stream()
                .filter(product -> product.getPrice() > 100)
                .forEach(System.out::println);
    }

    private static void totalValueOfProducts() {
        double totalValue = productMap.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.println("Total value of products: " + totalValue);
    }
}
