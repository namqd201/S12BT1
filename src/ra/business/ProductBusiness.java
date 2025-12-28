package ra.business;

import ra.entity.Product;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class ProductBusiness {
    private static ArrayList<Product> products = new ArrayList<>();

    // Thêm sản phẩm
    public static void addProduct(Scanner scanner) {
        Product p = new Product();

        while (true) {
            p.inputData(scanner);

            if (p.getProductName().length() < 10 || p.getProductName().length() > 50) {
                System.out.println("Tên sản phẩm không hợp lệ!");
                continue;
            }

            boolean isDuplicate = false;
            for (Product pr : products) {
                if (pr.getProductName().equalsIgnoreCase(p.getProductName())) {
                    isDuplicate = true;
                    break;
                }
            }
            if (isDuplicate) {
                System.out.println("Tên sản phẩm bị trùng!");
                continue;
            }

            if (p.getPrice() <= 0 || p.getQuantity() < 0 || p.getCategory().length() > 200) {
                System.out.println("Dữ liệu không hợp lệ!");
                continue;
            }
            break;
        }

        products.add(p);
        System.out.println("Thêm sản phẩm thành công!");
    }

    // Hiển thị danh sách
    public static void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        products.forEach(System.out::println);
    }

    // Cập nhật
    public static void updateProduct(Scanner scanner) {
        System.out.print("Nhập mã sản phẩm cần cập nhật: ");
        int id = Integer.parseInt(scanner.nextLine());

        for (Product p : products) {
            if (p.getProductId() == id) {
                System.out.print("Tên mới: ");
                p.setProductName(scanner.nextLine());

                System.out.print("Giá mới: ");
                p.setPrice(Float.parseFloat(scanner.nextLine()));

                System.out.print("Danh mục mới: ");
                p.setCategory(scanner.nextLine());

                System.out.print("Số lượng mới: ");
                p.setQuantity(Integer.parseInt(scanner.nextLine()));

                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }

    // Xóa
    public static void deleteProduct(Scanner scanner) {
        System.out.print("Nhập mã sản phẩm cần xóa: ");
        int id = Integer.parseInt(scanner.nextLine());

        for (Product p : products) {
            if (p.getProductId() == id) {
                products.remove(p);
                System.out.println("Xóa thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm!");
    }

    // Tìm kiếm theo tên
    public static void searchProduct(Scanner scanner) {
        System.out.print("Nhập từ khóa tìm kiếm: ");
        String keyword = scanner.nextLine().toLowerCase();

        boolean found = false;
        for (Product p : products) {
            if (p.getProductName().toLowerCase().contains(keyword)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sản phẩm!");
        }
    }

    // Sắp xếp giá tăng dần
    public static void sortByPriceAsc() {
        products.sort(Comparator.comparing(Product::getPrice));
        System.out.println("✅ Đã sắp xếp theo giá tăng dần!");
    }

    // Sắp xếp số lượng giảm dần
    public static void sortByQuantityDesc() {
        products.sort((a, b) -> b.getQuantity() - a.getQuantity());
        System.out.println("Đã sắp xếp theo số lượng giảm dần!");
    }
}
