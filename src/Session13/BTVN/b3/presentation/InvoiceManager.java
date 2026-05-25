package Session13.BTVN.b3.presentation;

import Session13.BTVN.b2.presentation.AttendanceManager;
import Session13.BTVN.b3.model.Invoice;
import Session13.BTVN.b3.model.Manage;

import java.util.ArrayList;
import java.util.Scanner;

public class InvoiceManager implements Manage<Invoice> {
    //A.
    public static Scanner sc = new Scanner(System.in);
    public static String InEnd = "----------------------------------------------------";
    public static int choice;
    public static ArrayList<Invoice> invoices = new ArrayList<>();

    //D.
    @Override
    public void add(Invoice invoice) {
        invoices.add(invoice);
    }

    @Override
    public void update(int index, Invoice invoice) {
        invoices.set(index, invoice);
    }

    @Override
    public void delete(int index) {
        invoices.remove(index);
    }

    @Override
    public void display() {
        for (int i = 0; i < invoices.size(); i++) {
            System.out.printf("%d. ID : %d, Mã hóa đơn : %s, Số tiền: %.1f\n",i+1,i+1,invoices.get(i).getCode(),invoices.get(i).getPrice());
        }
    }

    public void menu() {
        System.out.print("""
                **************** MENU QUẢN LÝ HÓA ĐƠN ****************
                1. Thêm hóa đơn
                2. Sửa hóa đơn
                3. Xóa hóa đơn
                4. Hiển thị danh sách hóa đơn
                5. Thoát
                """);
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public void task() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                Invoice invoice = new Invoice();
                invoice.inputData(sc);
                add(invoice);
                System.out.println("=> Hóa đơn đã được thêm thành công");
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                if (invoices.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                display();
                while (true) {
                    boolean flag = false;
                    System.out.print("Nhập id hóa đơn cần sửa: ");
                    int updateId = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < invoices.size(); i++) {
                        if ((i + 1) == updateId) {
                            flag = true;
                            while (true) {
                                System.out.print("Nhập mã hóa đơn mới: ");
                                String code = sc.nextLine();
                                if (!code.isEmpty()) {
                                    invoices.get(i).setCode(code);
                                    break;
                                }
                                System.out.println("Không được để trống !");
                            }
                            while (true) {
                                System.out.print("Nhập số tiền mới: ");
                                double price = Double.parseDouble(sc.nextLine());
                                if (price >= 0) {
                                    invoices.get(i).setPrice(price);
                                    break;
                                }
                                System.out.println("Vui lòng nhập số thực >=0 !");
                            }
                            update(i, invoices.get(i));
                            System.out.println("=> Sinh viên đã sửa thành công");
                            break;
                        }
                    }
                    if (!flag)
                        System.out.println("Không tìm thấy hóa đơn nào có id =" + updateId);
                    else break;
                }
                break;
            case 3:
                System.out.println(InEnd);
                if (invoices.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                display();
                while (true) {
                    System.out.print("Nhập id hóa đơn cần xóa: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    boolean find = false;
                    for (int i = 0; i < invoices.size(); i++) {
                        if ((i+1) == deleteId) {
                            find = true;
                            delete(i);
                            System.out.println("=> Đã xóa thành công hóa đơn");
                            break;
                        }
                    }
                    if (!find)
                        System.out.println("Không tìm thấy hóa đơn nào có id =" + deleteId);
                    else break;
                }
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                if (invoices.isEmpty()) {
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
        InvoiceManager invoiceManager = new InvoiceManager();   //khoi tao doi tuong
        while (true) {
            invoiceManager.menu();
            invoiceManager.task();
        }
    }
}
