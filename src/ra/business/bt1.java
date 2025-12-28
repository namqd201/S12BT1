package ra.business;
import ra.business.ProductBusiness;

import java.util.Scanner;
public class bt1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("******************** QUẢN LÝ SẢN PHẨM ********************");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Danh sách sản phẩm");
            System.out.println("3. Cập nhật sản phẩm theo mã sản phẩm");
            System.out.println("4. Xóa sản phẩm theo mã sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Sắp xếp sản phẩm theo số lượng giảm dần");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> ProductBusiness.addProduct(scanner);
                case 2 -> ProductBusiness.displayProducts();
                case 3 -> ProductBusiness.updateProduct(scanner);
                case 4 -> ProductBusiness.deleteProduct(scanner);
                case 5 -> ProductBusiness.searchProduct(scanner);
                case 6 -> ProductBusiness.sortByPriceAsc();
                case 7 -> ProductBusiness.sortByQuantityDesc();
                case 8 -> System.out.println("Thoát chương trình!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 8);
    }
}
