package Session13.BTVN.b1.model;

import java.util.Scanner;

public class Person {
    //A.
    private String name;
    private String email;
    private String number;
    //B.
    public Person() {
    }
    public Person(String name, String email, String number) {
        this.name = name;
        this.email = email;
        this.number = number;
    }
    //C.

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
    //D.
    //D.1:
    public void inputData(Scanner scanner){
        this.name= inputName(scanner);
        this.email=inputEmail(scanner);
        this.number=inputNumber(scanner);
    }
    private String inputNumber(Scanner scanner) {
        while (true) {
            System.out.print("Nhập số điện thoại người dùng: ");
            String number = scanner.nextLine();
            if (!number.isEmpty()) return number;
            System.out.println("Không được để trống !");
        }
    }
    private String inputEmail(Scanner scanner) {
        while (true) {
            System.out.print("Nhập email người dùng: ");
            String email = scanner.nextLine();
            if (!email.isEmpty()) {
                return email;
            }
            System.out.println("Không được để trống !");
        }
    }
    private String inputName(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tên người dùng: ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) return name;
            System.out.println("Không được để trống !");
        }
    }
    //D.2:
    public void displayData(){
        System.out.println("Tên: "+name+", Email: "+email+", Số điện thoại: "+number);
    }
}
