import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("1","A");
        map.put("2", "B");
        map.put("3", "C");
        map.put("4","D");

        System.out.println("===for each===");
        for (Map.entry<String, String> entry: map.entrySet()){
            System.out.println(entry.getkey() + ": " + entry.getValue());
        }
    }
    
}
