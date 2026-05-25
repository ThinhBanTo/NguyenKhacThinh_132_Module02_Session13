package Session13.BTVN.b4.model;

import java.util.Scanner;

public class Order {
    //A.
    private String id;
    private String name;
    //B.
    public Order() {
    }
    public Order(String id, String name) {
        this.id = id;
        this.name = name;
    }
    //C.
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
    //D
    public void inputData(Scanner scanner) {
        this.id = inputId(scanner);
        this.name = inputName(scanner);
    }

    private String inputId(Scanner scanner) {
        while (true) {
            System.out.print("Nhập mã đơn hàng: ");
            String id = scanner.nextLine();
            if (!id.isEmpty()) return id;
            System.out.println("Không được để trống !");
        }
    }
    private String inputName(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tên khách hàng: ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) return name;
            System.out.println("Không được để trống !");
        }
    }
}
