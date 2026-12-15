import java.util.function.Consumer;
// Reference to an Instance Method of a Particular Object

class InstanceReference {
    public static void main(String[] args) {

        Consumer<String> print = System.out::println;

        print.accept("Hello Java");
    }
}

// Explanation:
// - System.out is an existing object.
// - println() is its instance method.
// - System.out::println refers to that method.
// Telugu: Already create అయిన object ద్వారా instance method ని reference చేస్తాము.