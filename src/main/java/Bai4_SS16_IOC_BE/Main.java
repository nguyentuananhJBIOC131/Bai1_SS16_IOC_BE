package Bai4_SS16_IOC_BE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> productList = new ArrayList<>(Arrays.asList(
                new Product("Ao", 85.0),
                new Product("Quan", 120.0),
                new Product("Mu", 45.0),
                new Product("Giay", 150.0)
        ));

        ProductProcessor processor = new ProductProcessorImpl();

        System.out.println("KIEM TRA SAN PHAM DAT TIEN");
        if (processor.hasExpensiveProduct(productList)) {
            System.out.println("Co san pham dat tien trong danh sach.");
        } else {
            System.out.println("Khong co san pham dat tien.");
        }

        System.out.println("TONG GIA TRI KHO HANG");
        double totalValue = processor.calculateTotalValue(productList);
        System.out.println("Tong gia tri cac san pham: " + totalValue);

        System.out.println("DANH SACH SAN PHAM");
        ProductProcessor.printProductList(productList);
    }
}
