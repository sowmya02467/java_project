import java.util.Queue;
import java.util.LinkedList;

class QueueExample {
    public static void main(String[] args) {

        Queue<String> customers = new LinkedList<>();

        customers.add("Sowmya");
        customers.add("Ravi");
        customers.add("Priya");

        System.out.println(customers);

        System.out.println(customers.poll());
        System.out.println(customers);
    }
}