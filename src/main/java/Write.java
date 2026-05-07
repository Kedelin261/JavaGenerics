import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Write {

    public static void main(String[] args) {

        // Write: Problem 1
        // Declare a List of Integers and add the first five squares
        // to it: 1, 4, 9, 16, 25.
        List<Integer> squares = new ArrayList<>();
        squares.add(1);
        squares.add(4);
        squares.add(9);
        squares.add(16);
        squares.add(25);
        System.out.println(squares);

        // Write: Problem 2
        // Declare a Holder that contains the number 37, and
        // display it.
        Holder<Integer> numberHolder = new Holder<>(37);
        System.out.println(numberHolder);

        // Write: Problem 3
        // Declare a Holder that contains the String "Paris",
        // and display it.
        Holder<String> cityHolder = new Holder<>("Paris");
        System.out.println(cityHolder);

        // Write: Problem 4
        // Declare a Map that maps cities to their zip codes.
        // Each city should be stored as a String and each
        // zip code should be stored as an Integer.
        Map<String, Integer> cityZipCodes = new LinkedHashMap<>();

        // Write: Problem 5
        // Add the following values to the Map:
        // * Colorado Springs, Colorado (80911)
        // * Reynoldsburg, Ohio (43068)
        // * Rochester, New York (14617)
        cityZipCodes.put("Colorado Springs, Colorado", 80911);
        cityZipCodes.put("Reynoldsburg, Ohio", 43068);
        cityZipCodes.put("Rochester, New York", 14617);
        System.out.println(cityZipCodes);
    }

}
