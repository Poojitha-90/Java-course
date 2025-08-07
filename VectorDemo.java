import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) {
        // Create a Vector to store fruit names
        Vector<String> fruits = new Vector<>();

        // Add fruits to the vector
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("orange");
        fruits.add("grapes");
        fruits.add("mango");

        // Display the vector contents
        System.out.println("Fruits in the vector:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // Optional: show total count
        System.out.println("Total number of fruits: " + fruits.size());
    }
}

