import java.util.Queue;
import java.util.LinkedList;

class LinkedListQueue {
    public static void main(String[] args) {

        Queue<String> tasks = new LinkedList<>();

        tasks.offer("Email");
        tasks.offer("Payment");
        tasks.offer("Notification");

        System.out.println(tasks);

        System.out.println(tasks.poll());

        System.out.println(tasks);
    }
}