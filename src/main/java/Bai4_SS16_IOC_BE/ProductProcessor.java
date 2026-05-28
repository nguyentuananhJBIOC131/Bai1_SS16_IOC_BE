package Bai4_SS16_IOC_BE;
import java.util.List;
import java.util.function.Predicate;

public interface ProductProcessor {

    double calculateTotalValue(List<Product> products);

    static void printProductList(List<Product> products) {
        if (products == null || products.isEmpty()) {
            System.out.println("Danh sach san pham trong.");
            return;
        }
        products.forEach(p -> System.out.println(p.toString()));
    }

    default boolean hasExpensiveProduct(List<Product> products) {
        Predicate<Product> isExpensive = p -> p.getPrice() > 100;

        return products.stream().anyMatch(isExpensive);
    }
}