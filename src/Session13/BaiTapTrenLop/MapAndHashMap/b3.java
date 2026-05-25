package Session13.BaiTapTrenLop.MapAndHashMap;

import java.util.*;

public class b3 {
    public static Map<String, String> dictionary = new HashMap<>();
    public static Scanner sc = new Scanner(System.in);
    public static int choice;

    public static void menu() {
        System.out.println("""
                =============== QUẢN LÝ TỪ ĐIỂN ===============
                1. Tra cứu từ vựng
                2. Thêm từ mới
                3. Xóa từ vựng
                4. Hiển thị toàn bộ từ điển
                5. Thoát chương trình
                ===============================================
                """);
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public static void Task() {
        switch (choice) {
            case 1:
                System.out.print("Nhập từ vựng cần tra nghĩa: ");
                String word = sc.nextLine();
                if (dictionary.get(word) == null) {
                    System.out.println("Từ này chưa có trong từ điển!");
                } else System.out.println("Nghĩa tương ứng: " + dictionary.get(word));
                break;
            case 2:
                System.out.print("Nhập từ vựng: ");
                word = sc.nextLine();
                System.out.print("Nhập vào nghĩa: ");
                String transWord = sc.nextLine();
                int choiceUser = 0;
                if (dictionary.containsKey(word)) {
                    System.out.print("Từ vựng này đã có trong từ điển, cập nhật nghĩa mới không [ 1.Có/ 2.Không ]: ");
                    choiceUser = Integer.parseInt(sc.nextLine());
                }
                if (choiceUser==1 || !dictionary.containsKey(word)) {
                    dictionary.put(word, transWord);
                    System.out.println("=> Đã thêm mới từ vựng thành công");
                }
                break;
            case 3:
                System.out.print("Nhập từ vựng cần xóa: ");
                word = sc.nextLine();
                if (!dictionary.containsKey(word)) {
                    System.out.println("Từ vựng này không tồn tại, vui lòng thử lại !");
                } else {
                    dictionary.remove(word);
                    System.out.println("=> Xóa thành công ");
                }
                break;
            case 4:
                System.out.println("Hiển thị từ điển:");
                System.out.println("-------------------------------------");
                Set<Map.Entry<String, String>> setDictionary = dictionary.entrySet();
                for (Map.Entry<String, String> entry : setDictionary) {
                    System.out.printf("| %-15s | %15s |\n", entry.getKey(), entry.getValue());
                }
                System.out.println("-------------------------------------");
                break;
            case 5:
                System.out.println("Tạm biệt");
                System.exit(0);
            default:
                System.out.println("Bạn chỉ được chọn 1-5");
                break;
        }
    }
    public static void main(String[] args) {
        while (true) {
            menu();
            Task();
        }
    }
}
