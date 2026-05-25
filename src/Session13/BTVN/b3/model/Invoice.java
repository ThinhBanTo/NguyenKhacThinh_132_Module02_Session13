package Session13.BTVN.b3.model;

import java.util.Scanner;

public class Invoice {
    //A.
    private String code;
    private double price;

    //B.
    public Invoice() {
    }

    public Invoice(String code, double price) {
        this.code = code;
        this.price = price;
    }

    //C.
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    //D.
    public void inputData(Scanner scanner) {
        this.code = inputCode(scanner);
        this.price = inputPrice(scanner);
    }

    private String inputCode(Scanner scanner) {
        while (true) {
            System.out.print("Nhập mã hóa đơn: ");
            String code = scanner.nextLine();
            if (!code.isEmpty()) return code;
            System.out.println("Không được để trống !");
        }
    }
    private double inputPrice(Scanner scanner) {
        while (true) {
            System.out.print("Nhập số tiền: ");
            double price = Double.parseDouble(scanner.nextLine());
            if (price>=0) return price;
            System.out.println("Vui lòng nhập số thực >=0 !");
        }
    }
}
