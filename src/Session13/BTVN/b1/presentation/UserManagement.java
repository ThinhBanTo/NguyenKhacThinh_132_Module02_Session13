package Session13.BTVN.b1.presentation;

import Session13.BTVN.b1.model.Person;

import java.util.LinkedList;
import java.util.Scanner;

public class UserManagement {
    public static Scanner sc = new Scanner(System.in);
    public static String InEnd="----------------------------------------------------";
    public static int choice;
    public static LinkedList<Person> persons = new LinkedList<Person>();

    public static void menu() {
        System.out.print("""
                **************** QUẢN LÝ NGƯỜI DÙNG ****************
                1. Thêm người dùng
                2. Xóa người dùng
                3. Hiển thị danh sách người dùng
                4. Thoát
                """);
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }
    public static void task() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                Person person = new Person();
                person.inputData(sc);
                persons.add(person);
                System.out.println("=> Thêm người dùng thành công");
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                if (persons.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                while (true) {
                    System.out.print("Nhập email người dùng để xóa: ");
                    String deleteEmail = sc.nextLine();
                    boolean find = false;
                    for (Person p : persons) {
                        if (p.getEmail().equals(deleteEmail)) {
                            find = true;
                            persons.remove(p);
                            System.out.println("=> Xóa người dùng thành công");
                            break;
                        }
                    }
                    if (!find) System.out.println("Email người dùng này không có trong danh sách, thử lại:");
                    else break;
                }
                System.out.println(InEnd);
                break;
            case 3:
                System.out.println(InEnd);
                if (persons.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("Danh sách người dùng:");
                for (Person p : persons) {
                    p.displayData();
                }
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                System.out.println("Thoát thành công !");
                System.out.println(InEnd);
                System.exit(0);
            default:
                System.out.println(InEnd);
                System.out.println("Chỉ được chọn 1-4 !");
                System.out.println(InEnd);
                break;
        }
    }
    public static void main(String[] args) {
        while (true) {
            menu();
            task();
        }
    }
}
