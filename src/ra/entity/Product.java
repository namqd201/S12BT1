package ra.entity;

import java.util.Scanner;

public class Product {
    private static int autoId = 1;

    private int productId;
    private String productName;
    private float price;
    private String category;
    private int quantity;

    public Product() {
        this.productId = autoId++;
    }

    public Product(String productName, float price, String category, int quantity) {
        this.productId = autoId++;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
    }

    // Getter & Setter
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Nhập dữ liệu
    public void inputData(Scanner scanner) {
        System.out.print("Nhập tên sản phẩm (10-50 ký tự): ");
        this.productName = scanner.nextLine();

        System.out.print("Nhập giá sản phẩm (>0): ");
        this.price = Float.parseFloat(scanner.nextLine());

        System.out.print("Nhập loại sản phẩm (tối đa 200 ký tự): ");
        this.category = scanner.nextLine();

        System.out.print("Nhập số lượng tồn kho (>=0): ");
        this.quantity = Integer.parseInt(scanner.nextLine());
    }

    @Override
    public String toString() {
        return "ID: " + productId +
                " | Name: " + productName +
                " | Price: " + price +
                " | Category: " + category +
                " | Quantity: " + quantity;
    }
}
