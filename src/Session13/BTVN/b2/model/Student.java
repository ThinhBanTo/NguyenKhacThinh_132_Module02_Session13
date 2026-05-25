package Session13.BTVN.b2.model;

import java.util.Scanner;

public class Student {
    //A
    private int id;
    private String name;
    //B
    public Student() {
    }
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    //C.

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    //D.
    public void inputData(Scanner scanner) {
        this.id= inputID(scanner);
        this.name=inputName(scanner);
    }
    private int inputID(Scanner scanner) {
            System.out.print("Nhập id sinh viên: ");
            int id = Integer.parseInt(scanner.nextLine());
            return id;
    }
    private String inputName(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tên sinh viên: ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) return name;
            System.out.println("Không được để trống !");
        }
    }
}
