package Session13.BaiTapTrenLop.CartItemManagement;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CartItem {
    //
    static List<CartItem> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    private String id;
    private String name;
    private double price;
    private int quantity;

    //
    public CartItem() {
    }

    public CartItem(String id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    //
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    //
    public void menu() {
        System.out.print("""
                =============== QUẢN LÝ GIỎ HÀNG ===============
                1. Thêm sản phẩm
                2. Sửa giá sản phẩm
                3. Xoá sản phẩm
                4. Xem giỏ hàng & Tính tiền
                5. Thoát
                =================================================
                Lựa chọn của bạn: 
                """);
        int choice = Integer.parseInt(sc.nextLine());
        switch (choice) {
            case 1:
                System.out.print("Nhập mã ID ");
                String id = sc.nextLine();
                System.out.print("Nhập tên: ");
                String name= sc.nextLine();
                System.out.print("Nhập giá (VNĐ): ");
                double price = Double.parseDouble(sc.nextLine());
                System.out.print("Nhập số lượng: ");
                int quantity = Integer.parseInt(sc.nextLine());
                cart.add(new CartItem(id, name, price, quantity));
                System.out.println("=> Đã thêm thành công");
                break;
            case 2:
                System.out.print("Nhập ID sản phẩm cần sửa: ");
                String updateID= sc.nextLine();
                for (CartItem cart : cart) {
                    if (cart.getId().equals(updateID)) {
                        //sửa
                    }
                }
                break;
            case 3:
                //remove để xóa
                break;
            case 4:
                //xem giỏ hàng tính tiền
                break;
            case 5:
                System.out.println("Tạm biệt !");
                System.exit(0);
                break;
        }
    }

    public static void main(String[] args) {


    }
}
