import java.util.function.Consumer;

class MethodReferencePractice {
    public static void main(String[] args) {

        Consumer<String> printName =
                System.out::println;   //output = sowmya

        printName.accept("Sowmya");
    }
}