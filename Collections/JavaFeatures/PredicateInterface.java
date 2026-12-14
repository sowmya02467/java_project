
import java.util.function.Predicate;

class PredicateInterface {
    public static void main(String[] args) {

        Predicate<Integer> checkEven = num -> num % 2 == 0;

        System.out.println(checkEven.test(10));
        System.out.println(checkEven.test(7));
    }
}
