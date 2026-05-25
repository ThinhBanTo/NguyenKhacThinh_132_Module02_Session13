package Session13.BTVN.b5.presentation;

import Session13.BTVN.b4.model.Order;
import Session13.BTVN.b5.model.Student;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
    public static Scanner sc = new Scanner(System.in);
    public static String InEnd = "----------------------------------------------------";
    public static int choice;
    public static ArrayList<Student> students = new ArrayList<>();

    //chuan hoa ho ten:
    public static String fixName(String name){
        String nameStrim = name.trim().replaceAll("\\s+"," ");
        String[] names = nameStrim.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String s : names) {
            sb.append(Character.toUpperCase(s.charAt(0))).append(s.substring(1).toLowerCase()).append(" ");
        }
        sb.delete(sb.length()-1, sb.length());
        return sb.toString();
    }
    public static void menu() {
        System.out.print("""
                **************** MENU ****************
                1. Nhập danh sách sinh viên
                2. Hiển thị danh sách sinh viên
                3. Tìm kiếm sinh viên theo tên
                4. Phân loại sinh viên theo GPA
                0. Thoát chương trình
                """);
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public static void task() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                System.out.print("Nhập số lượng sinh viên muốn thêm: ");
                int addAmount = Integer.parseInt(sc.nextLine());
                int count = 1;
                if (addAmount > 0) {
                    for (int i = 0; i < addAmount; i++) {
                        System.out.println();
                        System.out.println("Sinh viên thứ " + count++);
                        System.out.print("Nhập tên sinh viên: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập GPA: ");
                        double gpa = Double.parseDouble(sc.nextLine());
                        Student student = new Student(fixName(name), gpa);
                        students.add(student);
                    }
                    System.out.println("=> Danh sách sinh viên đã được thêm thành công");
                }
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                if (students.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                for (Student student : students) {
                    student.printData();
                }
                System.out.println(InEnd);
                break;
            case 3:
                System.out.println(InEnd);
                if (students.isEmpty()) {
                    System.out.println("Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                while (true) {
                    System.out.print("Nhập tên sinh viên cần tìm: ");
                    String findName = sc.nextLine();
                    String fixFindName = fixName(findName);
                    System.out.println("Danh sách sinh viên tương ứng:");
                    boolean find = false;
                    for (Student student : students) {
                        if (student.getName().equals(fixFindName)) {
                            find = true;
                            student.printData();
                            break;
                        }
                    }
                    if (!find)
                        System.out.println("Không tìm thấy sinh viên nào có tên là " + fixFindName);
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
                for (Student student : students) {
                    student.printData();
                    String rank;
                    if (student.getGpa()>=8.5) rank="Xuất xắc";
                    else if (student.getGpa()>=7) rank="Giỏi";
                    else if (student.getGpa()>=5.5) rank="Khá";
                    else rank="Trung bình/Yếu";
                    System.out.println("=> Xếp loại học lực: "+rank);
                }
                System.out.println(InEnd);
                break;
            case 0:
                System.out.println(InEnd);
                System.out.println("Thoát thành công !");
                System.out.println(InEnd);
                System.exit(0);
            default:
                System.out.println(InEnd);
                System.out.println("Chỉ được chọn 0-4 !");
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
