import java.util.Hashtable;
import java.util.Map;

class HashtableExample {
    public static void main(String[] args) {

        Map<Integer, String> employees = new Hashtable<>();

        employees.put(101, "Sowmya");
        employees.put(102, "Ravi");
        employees.put(103, "Priya");

        System.out.println(employees);
    }
}