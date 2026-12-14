import java.util.function.Function;

class FunctionalMethodPractise {
    public static void main(String[] args) {

        Function<String, String> convert =
                name -> name.toLowerCase();

        System.out.println(convert.apply("HELLO JAVA"));
    }
}