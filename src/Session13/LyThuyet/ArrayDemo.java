package Session13.LyThuyet;

//phuong thuc Generic
public class ArrayDemo {
    public static <T> void printArray(T[] array) {
        for (T obj : array) {
            System.out.print(obj+" ");
        }
        System.out.println();
    }
    //?: cũng là bất kì kiểu dữ liệu, nhưng có thể (extend: ràng buộc dữ liệu phải kế thừa dữ lệu sau)
    public static Generic<? extends Number> getGeneric(){
//        return new Generic<>(new Date()); //lỗi
        return new Generic<>(2);
    }
    public static void main(String[] args) {
        Integer[] intArr = new Integer[]{1, 2, 3, 4, 5};
        Character[] charArr = new Character[]{'a', 'b', 'c', 'd', 'e'};
        Double[] doubleArr = new Double[]{1.1, 2.2, 3.3, 4.4};
        printArray(intArr);
        printArray(charArr);
        printArray(doubleArr);
    }
}
