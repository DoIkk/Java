import java.util.List;

public class StreamExample {
    public static void main(String[] args){
        List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);
        numbers.stream().filter(t -> t > 5).map(t -> t * 2).forEach(n -> System.out.println(n));
        
    }
}
