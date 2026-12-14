import java.util.ArrayList;
import java.util.function.Consumer;

class ConsumerPractice {
    public static void main(String[] args) {

        ArrayList<String> customers = new ArrayList<>();

        customers.add("Sowmya");
        customers.add("Ravi");
        customers.add("Priya");

        Consumer<String> printCustomer =
                name -> System.out.println(name);

        customers.forEach(printCustomer);
    }
}