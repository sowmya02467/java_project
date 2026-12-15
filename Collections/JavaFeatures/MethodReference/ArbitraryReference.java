import java.util.function.Function;
// Reference to an Instance Method of an Arbitrary Object of a Particular Type
class ArbitraryReference {
    public static void main(String[] args) {

        Function<String, String> upper = String::toUpperCase;

        System.out.println(upper.apply("hello"));
    }
}


// Explanation:
// - String::toUpperCase refers to the String class's instance method.
// - The input String becomes the object on which the method is called.
// - Here, "hello" becomes "HELLO".
// Telugu: మనం ముందుగా object create చేయము. Input గా వచ్చిన object మీద method execute అవుతుంది.