import java.util.ArrayList;
import java.util.List;

public class ListExample {  

    public static void main(String[] args){
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");
        list.add("Banana");

        System.out.println("전체: " + list);
        System.out.println("첫 번째 요소: " + list.get(0));
        System.out.println("Banana 포함? " + list.contains("Banana"));
        
        list.remove("Orange");
        System.out.println("Orange 삭제 후: " + list);
        System.out.println("for-each 순회:");
        for (String fruit : list) {
            System.out.println("-" + fruit);
        }
        System.out.println("인덱스 기반 for문:");
        for (int i = 0;i<list.size();i++){
            System.out.println(list.get(i));
        }
    }
}
