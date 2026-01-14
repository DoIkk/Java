import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args){
        Queue<String> queue = new LinkedList<>();
        queue.offer("A");
        queue.offer("B");
        queue.offer("C");
        queue.offer("A");
        System.out.println(queue.size());

        for (String item : queue){
            System.out.println(item);
        }
        while(!queue.isEmpty()){
            System.out.println(queue.poll());
        }
        Iterator<String> it = queue.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }
    }
}
