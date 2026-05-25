package Session13.BTVN.b4.presentation;

import Session13.BTVN.b3.model.Manage;
import Session13.BTVN.b4.model.Order;

import java.util.ArrayList;
import java.util.Scanner;

public class OrderManager implements Manage<Order> {
    //A.
    public static Scanner sc = new Scanner(System.in);
    public static String InEnd = "----------------------------------------------------";
    public static int choice;
    public static ArrayList<Order> orders = new ArrayList<>();

    //D.
    @Override
    public void add(Order order) {
        orders.add(order);
    }

    @Override
    public void update(int index, Order order) {
        orders.set(index, order);
    }

    @Override
    public void delete(int index) {
        orders.remove(index);
    }

    @Override
    public void display() {
        for (int i = 0; i < orders.size(); i++) {
            System.out.printf("%d. Mã đơn hàng : %s, Tên khách hàng: %s\n",i+1,orders.get(i).getId(),orders.get(i).getName());
        }
    }

    public void menu() {
        System.out.print("""
                **************** MENU QUẢN LÝ ĐƠN HÀNG ****************
                1. Thêm đơn hàng
                2. Sửa đơn hàng
                3. Xóa đơn hàng
                4. Hiển thị danh sách đơn hàng
                5. Thoát
                """);
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public void task() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                Order order = new Order();
                order.inputData(sc);
                add(order);
                System.out.println("=> Đơn hàng đã được thêm thành công");
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                if (orders.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                display();
                while (true) {
                    boolean flag = false;
                    System.out.print("Nhập mã đơn hàng cần sửa: ");
                    String updateId = sc.nextLine();
                    for (int i=0; i<orders.size(); i++) {
                        if (orders.get(i).getId().equalsIgnoreCase(updateId)) {
                            flag = true;
                            while (true) {
                                System.out.print("Nhập tên khách hàng mới: ");
                                String name = sc.nextLine();
                                if (!name.isEmpty()) {
                                    orders.get(i).setName(name);
                                    break;
                                }
                                System.out.println("Không được để trống !");
                            }
                            update(i, orders.get(i));
                            System.out.println("=> Đơn hàng đã sửa thành công");
                            break;
                        }
                    }
                    if (!flag)
                        System.out.println("Không tìm thấy đơn hàng nào có id = " + updateId);
                    else break;
                }
                break;
            case 3:
                System.out.println(InEnd);
                if (orders.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                display();
                while (true) {
                    System.out.print("Nhập mã đơn hàng cần xóa: ");
                    String deleteId = sc.nextLine();
                    boolean find = false;
                    for (int i = 0; i < orders.size(); i++) {
                        if (orders.get(i).getId().equalsIgnoreCase(deleteId)) {
                            find = true;
                            delete(i);
                            System.out.println("=> Đã xóa thành công đơn hàng");
                            break;
                        }
                    }
                    if (!find)
                        System.out.println("Không tìm thấy đơn hàng nào có id = " + deleteId);
                    else break;
                }
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                if (orders.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                display();
                System.out.println(InEnd);
                break;
            case 5:
                System.out.println(InEnd);
                System.out.println("Thoát thành công !");
                System.out.println(InEnd);
                System.exit(0);
            default:
                System.out.println(InEnd);
                System.out.println("Chỉ được chọn 1-5 !");
                System.out.println(InEnd);
                break;
        }
    }

    public static void main(String[] args) {
        OrderManager orderManager = new OrderManager();   //khoi tao doi tuong
        while (true) {
            orderManager.menu();
            orderManager.task();
        }
    }
}
