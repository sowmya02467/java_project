import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

class SetPractice{
    public static void main(String[] args){
        // Set<String> employees = new HashSet<>();  // syntax to remenber of sets and their types
//  LinkedHashSet<String> employees = new LinkedHashSet<>();

//         employees.add("sowmya");
//           employees.add("sowmya");
//             employees.add("snoopy");
//               employees.add("priya");

//               System.out.println(employees);
//                 System.out.println(employees.size());

//here trees in sets okay 
 TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10);

        System.out.println(numbers);
    }
}