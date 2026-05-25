package Session13.LyThuyet;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class LearnMap {
    public static void main(String[] args) {
        //hashMap : mảng băm
        Map<String,String> hashMap = new HashMap<>();
        hashMap.put("mouse","con chuột");
        hashMap.put("cat","con mèo");
        hashMap.put("dog","con chó");
        System.out.println(hashMap);
        //linked hashMap - theo thứ tự truyền vào
        Map<String,String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("mouse","con chuột");
        linkedHashMap.put("cat","con mèo");
        linkedHashMap.put("dog","con chó");
        System.out.println(linkedHashMap);
        //Tree map : sắp theo đúng alphabet
        Map<String,String> map = new TreeMap<>();
        map.put("cat","con mèo");

        //remove:
        hashMap.remove("dog");
        System.out.println(hashMap);
        //Kiem tra ton tai:
        hashMap.containsKey("dog");
    }
}
