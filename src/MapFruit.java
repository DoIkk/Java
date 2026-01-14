import java.util.HashMap;
import java.util.Map;

public class MapFruit {
    public static void main(String[] args){
        Map<String, String> map = new HashMap<>();
        map.put("1", "Apple");
        map.put("2", "Banana");
        map.put("3","Orange");
        map.put("4","Banana");

        System.out.println("전체: " + map);
        System.out.println("Key=1의 값 " + map.get("1"));
        System.out.println("Banana 포함? " + map.containsValue("Banana"));
        map.remove("4");
        System.out.println("Map 크기: " + map.size());
        for (Map.Entry<String, String> entry : map.entrySet()){

        }
        
    }
}
