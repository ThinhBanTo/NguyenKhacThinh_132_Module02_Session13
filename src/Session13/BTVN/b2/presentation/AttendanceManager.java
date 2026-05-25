package Session13.BTVN.b2.presentation;

import Session13.BTVN.b1.model.Person;
import Session13.BTVN.b1.presentation.UserManagement;
import Session13.BTVN.b2.model.Manage;
import Session13.BTVN.b2.model.Student;

import java.util.ArrayList;
import java.util.Scanner;

import static Session13.BTVN.b1.presentation.UserManagement.persons;

//truyen vao T=Student
public class AttendanceManager implements Manage<Student> {
    //A.
    public static Scanner sc = new Scanner(System.in);
    public static String InEnd = "----------------------------------------------------";
    public static int choice;
    public static ArrayList<Student> students = new ArrayList<>();

    //D.
    @Override
    public void add(Student student) {
        students.add(student);
    }

    @Override
    public void update(int index, Student student) {
        students.set(index, student);
    }

    @Override
    public void delete(int index) {
        students.remove(index);
    }

    @Override
    public void display() {
        int count = 1;
        for (Student student : students) {
            System.out.println(count + ". ID : " + student.getId() + ", Tên sinh viên : " + student.getName());
            count++;
        }
    }

    public void menu() {
        System.out.print("""
                **************** MENU QUẢN LÝ ĐIỂM DANH ****************
                1. Thêm sinh viên
                2. Sửa sinh viên
                3. Xóa sinh viên
                4. Hiển thị danh sách sinh viên
                5. Thoát
                """);
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public void task() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                Student student = new Student();
                student.inputData(sc);
                add(student);
                System.out.println("=> Sinh viên đã được thêm thành công");
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                if (students.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                while (true) {
                    boolean flag = false;
                    System.out.print("Nhập id sinh viên cần sửa: ");
                    int updateId = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).getId() == updateId) {
                            flag = true;
                            System.out.print("Nhập tên mới sinh viên: ");
                            String name = sc.nextLine();
                            students.get(i).setName(name);
                            update(i, students.get(i));
                            System.out.println("=> Sinh viên đã sửa thành công");
                            break;
                        }
                    }
                    if (!flag)
                        System.out.println("Không tồn tại sinh viên có id " + updateId + " trong danh sách, thử lại:");
                    else break;
                }
                break;
            case 3:
                System.out.println(InEnd);
                if (students.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                display();
                while (true) {
                    System.out.print("Nhập id sinh viên cần xóa: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    boolean find = false;
                    for (int  i = 0; i < students.size(); i++) {
                        if (students.get(i).getId() == deleteId) {
                            find = true;
                            delete(i);
                            System.out.println("=> Đã xóa thành công sinh viên");
                            break;
                        }
                    }
                    if (!find) System.out.println("Không tồn tại sinh viên có id " + deleteId + " trong danh sách, thử lại:");
                    else break;
                }
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                if (students.isEmpty()) {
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
        AttendanceManager manager = new AttendanceManager();   //khoi tao doi tuong
        while (true) {
            manager.menu();
            manager.task();
        }
    }
}
