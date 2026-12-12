import java.util.HashMap;
import java.util.Map;

class MapPractice {
    public static void main(String[] args) {

        Map<Integer, String> employees = new HashMap<>();

        employees.put(101, "Sowmya");
        employees.put(102, "Ravi");
        employees.put(103, "Priya");

        System.out.println(employees);

        System.out.println(employees.get(101));
    }
}