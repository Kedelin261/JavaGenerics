// Read: Problem 6
// Define a generic class named Holder that can store one value of any reference type.
public class Holder<Type> {

    // Read: Problem 7
    // Declare a private field that stores the value placed inside this Holder.
    private Type t;

    // Read: Problem 8
    // Create a constructor that accepts a value of the generic type and stores it in the field.
    public Holder(Type t) {
        this.t = t;
    }

    // Read: Problem 9
    // Return the value currently stored in the Holder.
    public Type getValue() {
        return t;
    }

    // Read: Problem 10
    // Override toString so printing a Holder shows the value it contains.
    @Override
    public String toString() {
        return "This is a Holder that contains: {" + t + '}';
    }

    // Summary:
    // This generic class stores a single value of a specified type, returns that value when
    // requested, and provides a readable String description when the object is printed.
}
