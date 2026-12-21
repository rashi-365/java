import java.util.LinkedList;
import java.util.Queue;

public class Queues {
    public static void main (String[] args){
        Queue<String> queue = new LinkedList<String>();

        //add = enqueue , offer()
        //remove = dequeue , pull()
        //peek

        queue.offer("Rashi");
        queue.offer("Money");
        queue.offer("1 Million");
        queue.offer("Everyday");
        //System.out.println(queue.peek());
        //queue.poll();

        System.out.print(queue);
    }
}
