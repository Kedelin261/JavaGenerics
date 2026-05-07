import java.util.ArrayList;
import java.util.List;

public class Read {
    public static void main(String[] args) {

        // Read: Problem 1
        // Create an ArrayList that will only store Integer values.
        List<Integer> myAges = new ArrayList<>();

        // Read: Problem 2
        // Store the Integer wrapper object 22 in x through autoboxing.
        Integer x = 22;
        // Print the value stored in x.
        System.out.println(x); // Output: 22

        // Read: Problem 3
        // Add the value from x to the list.
        myAges.add(x);
        // Add another Integer to the list using Integer.valueOf.
        myAges.add(Integer.valueOf(25));
        // Add 27 to the list using autoboxing.
        myAges.add(27);

        // Read: Problem 4
        // Retrieve the value at index 2 from the list, unbox it into an int, and store it in a.
        int a = myAges.get(2);
        // Print the value stored in a.
        System.out.println(a); // Output: 27

        // Read: Problem 5
        // Create a Holder that stores the String "Portland".
        Holder<String> myHolder = new Holder<>("Portland");
        // Print the Holder object, which calls its toString method.
        System.out.println(myHolder); // Output: This is a Holder that contains: {Portland}

        // Summary:
        // This program demonstrates Java generics, wrapper classes, autoboxing, and unboxing.
        // It creates a list of Integer objects, retrieves a value from the list, and uses a
        // generic Holder class to store and display a String value.
    }
}
