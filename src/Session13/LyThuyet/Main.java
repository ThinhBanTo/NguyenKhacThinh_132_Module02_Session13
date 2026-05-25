package Session13.LyThuyet;

public class Main {
    public static void main(String[] args) {
        //demo thử: cái generic cơ bản
        Generic <Integer> list = new Generic<Integer>(2);
        System.out.println(list.get());
        list.set(3);
        System.out.println(list.get());
    }
}
