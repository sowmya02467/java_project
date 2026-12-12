import java.util.TreeMap;
import java.util.Map;

class TreeMapExample {
    public static void main(String[] args) {

        Map<Integer, String> employees = new TreeMap<>();

        employees.put(103, "Priya");
        employees.put(101, "Sowmya");
        employees.put(102, "Ravi");

        System.out.println(employees);
    }
}