/*
 * Let's learn more ArrayList methods and iteration!
 *
 * More methods:
 *   list.remove(index)      - remove element at index (list shrinks)
 *   list.contains(value)    - returns true if value is in the list
 *   list.add(index, value)  - insert at a specific position
 *
 * Loop through ArrayList exactly like arrays:
 *   for (int i = 0; i < list.size(); i++) { list.get(i) ... }
 *   for (String item : list) { ... }
 *
 * Run with: java src/chapter7/Exercise7b.java
 */

import java.util.ArrayList;

class Exercise7b {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<String>();
        cities.add("Houston");
        cities.add("Austin");
        cities.add("Dallas");
        cities.add("San Antonio");
        cities.add("El Paso");

        // For-each loop
        System.out.println("All cities:");
        for (String city : cities) {
            System.out.println("  " + city);
        }

        // contains()
        System.out.println("Has Austin? " + cities.contains("Austin"));
        System.out.println("Has Miami? " + cities.contains("Miami"));

        // remove by index
        cities.remove(1);  // removes "Austin"
        System.out.println("After remove: " + cities);

        // insert at specific index
        cities.add(1, "Lubbock");
        System.out.println("After insert: " + cities);

        /*
         * Now try the exercises below!
         */

        // Create an ArrayList<Integer> called 'temps' with 6 temperature values

        // Use a standard for loop to calculate and print the sum of all temps

        // Use a for-each loop to count how many temps are above 80 and print the count

        // Check if the list contains the value 72 and print the result

        // Remove the element at index 0 and print the updated list

        // Add 95 at the beginning (index 0) and print the updated list

        // Use a for-each loop to print each temperature along with "hot" (>=80) or "cool" (<80)
    }
}
