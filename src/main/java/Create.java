import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Create {
    public static void main(String[] args) {

        // Create: Problem 1
        // Write code to create a List of Maps. The variable name
        // should be world. Each Map should use Strings for the
        // keys and Integers for the values.
        List<Map<String, Integer>> world = new ArrayList<>();

        // Create: Problem 2
        // Create a Map with the variable name usa. In this Map,
        // insert the following set of cities and population numbers:
        // New York City -> 8,600,000
        // Los Angeles -> 4,000,000
        // Chicago -> 2,700,000
        // Houston -> 2,400,000
        // Then, add this Map to the List of Maps (world).
        Map<String, Integer> usa = new LinkedHashMap<>();
        usa.put("New York City", 8_600_000);
        usa.put("Los Angeles", 4_000_000);
        usa.put("Chicago", 2_700_000);
        usa.put("Houston", 2_400_000);
        world.add(usa);

        // Create: Problem 3
        // Create another Map with the variable name canada. In
        // this Map, insert the following set of cities and
        // population numbers:
        // Toronto -> 5,400,000
        // Montreal -> 3,500,000
        // Vancouver -> 2,300,000
        // Calgary -> 1,200,000
        // Add this Map to the List of Maps (world).
        Map<String, Integer> canada = new LinkedHashMap<>();
        canada.put("Toronto", 5_400_000);
        canada.put("Montreal", 3_500_000);
        canada.put("Vancouver", 2_300_000);
        canada.put("Calgary", 1_200_000);
        world.add(canada);

        // Create: Problem 4
        // Write code to retrieve the second key-value pair
        // from the first list. Print out the key and the
        // value.
        Map.Entry<String, Integer> secondUsaEntry = new ArrayList<>(world.get(0).entrySet()).get(1);
        System.out.println(secondUsaEntry.getKey() + " -> " + secondUsaEntry.getValue());

        // Create: Problem 5
        // Write code to retrieve the first key-value pair
        // from the second list. Print out the key and the
        // value.
        Map.Entry<String, Integer> firstCanadaEntry = new ArrayList<>(world.get(1).entrySet()).get(0);
        System.out.println(firstCanadaEntry.getKey() + " -> " + firstCanadaEntry.getValue());
    }
}
