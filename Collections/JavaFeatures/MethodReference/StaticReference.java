import java.util.function.Function;
//see this method is method reference = type 1 okay = StaticReference 
class StaticReference {
    public static void main(String[] args) {

        Function<String, Integer> convert = Integer::parseInt;

        System.out.println(convert.apply("100"));  // output = 100
    }
}