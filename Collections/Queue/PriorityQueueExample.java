import java.util.PriorityQueue;
import java.util.Queue;

class PriorityQueueExample {
    public static void main(String[] args) {

        Queue<Integer> numbers = new PriorityQueue<>();

        numbers.offer(50);
        numbers.offer(10);
        numbers.offer(30);
        numbers.offer(20);

        System.out.println(numbers.peek());

        while (!numbers.isEmpty()) {
            System.out.println(numbers.poll());
        }
    }
}