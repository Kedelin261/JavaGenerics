import java.util.ArrayList;
import java.util.List;

public class Fix {
    public static void main(String[] args) {

        // Fix: Problem 1
        // Bug: The code tried to cast a String from the list into an Integer.
        // I found it by reading the generic type of the list: List<String> means v.get(0)
        // returns a String, so casting it to Integer would cause a ClassCastException.
        List<String> v = new ArrayList<>();
        v.add("test");
        String text = v.get(0);
        System.out.println(text);

        // Fix: Problem 2
        // Bug: The list stores Integer values, but 3.14 is a double literal.
        // IDE error: The method add(Integer) in the type List<Integer> is not applicable for the arguments (double).
        List<Integer> myNumbers = new ArrayList<>();
        myNumbers.add(3);
        System.out.println(myNumbers);

        // Fix: Problem 3
        // Bug: The Holder was declared as Holder<Integer> but was given a String value.
        // IDE error: Cannot infer type arguments for Holder<>.
        // I also noticed the program tried to cast the stored value to Integer even though the actual value was text.
        Holder<String> holder1 = new Holder<>("Indianapolis");
        System.out.println(holder1);
        System.out.println(holder1.getValue());

        // Fix: Problem 4
        // Bug: Java generics cannot use primitive types like int.
        // IDE error: Unexpected bound.
        Holder<Integer> holder2 = new Holder<>(35);
        System.out.println(holder2);

        // Fix: Problem 5
        // Bug: myTemps.get(0) returns a Double, so assigning it directly to int is a type mismatch.
        // IDE error: Type mismatch: cannot convert from Double to int.
        List<Double> myTemps = new ArrayList<>();
        myTemps.add(72.0);
        double g = myTemps.get(0);
        System.out.println(g);
    }
}
