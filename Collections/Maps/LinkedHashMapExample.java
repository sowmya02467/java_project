import java.util.LinkedHashMap;
import java.util.Map;

class LinkedHashMapExample {
    public static void main(String[] args) {

        Map<Integer, String> employees = new LinkedHashMap<>();

        employees.put(103, "Priya");
        employees.put(101, "Sowmya");
        employees.put(102, "Ravi");

        System.out.println(employees);
    }
}