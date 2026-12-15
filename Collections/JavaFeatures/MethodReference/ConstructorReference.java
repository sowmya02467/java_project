import java.util.function.Supplier;
import java.util.ArrayList;

class ConstructorReference {
    public static void main(String[] args) {

        Supplier<ArrayList<String>> createList = ArrayList::new;

        ArrayList<String> names = createList.get();

        names.add("Sowmya");

        System.out.println(names);
    }
}

// Explanation:
// - ArrayList::new refers to the ArrayList constructor.
// - get() creates a new ArrayList object.
// Telugu: Constructor ని direct గా call చేయకుండా, constructor reference ద్వారా కొత్త object create చేస్తాము.