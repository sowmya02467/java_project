import java.util.ArrayDeque;
import java.util.Deque;

class ArrayDequeExample {
    public static void main(String[] args) {

        Deque<String> tasks = new ArrayDeque<>();

        tasks.addFirst("Payment");
        tasks.addLast("Email");
        tasks.addLast("Notification");

        System.out.println(tasks);

        System.out.println(tasks.removeFirst());
        System.out.println(tasks.removeLast());

        System.out.println(tasks);
    }
}