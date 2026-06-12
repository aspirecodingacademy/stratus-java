/*
 * Let's learn about ArrayList!
 *
 * Unlike arrays, an ArrayList can grow and shrink in size.
 * It must be imported from java.util.
 *
 * Key differences from arrays:
 *   Array:     int[] temps = new int[7];          -- fixed size, uses []
 *   ArrayList: ArrayList<Integer> temps = new...  -- flexible, uses methods
 *
 * The type in <> uses wrapper types: Integer (not int), Double (not double).
 *
 * Common methods:
 *   list.add(value)         - add to end
 *   list.get(index)         - get element at index
 *   list.size()             - number of elements (not .length!)
 *   list.set(index, value)  - replace element at index
 *
 * Run with: java src/chapter7/Exercise7a.java
 */

import java.util.ArrayList;

class Exercise7a {
    public static void main(String[] args) {
        ArrayList<Integer> temperatures = new ArrayList<Integer>();

        temperatures.add(75);
        temperatures.add(78);
        temperatures.add(72);
        temperatures.add(80);

        System.out.println("Temperatures: " + temperatures);
        System.out.println("Size: " + temperatures.size());
        System.out.println("First: " + temperatures.get(0));
        System.out.println("Last: " + temperatures.get(temperatures.size() - 1));

        // Update an element
        temperatures.set(2, 85);
        System.out.println("After update: " + temperatures);

        // String ArrayList
        ArrayList<String> cities = new ArrayList<String>();
        cities.add("Houston");
        cities.add("Austin");
        cities.add("Dallas");
        System.out.println("Cities: " + cities);

        /*
         * Notice ArrayList prints nicely with brackets!
         * Also: size() for ArrayList vs length for arrays.
         *
         * Now try the exercises below!
         */

        // Create an ArrayList<String> called 'conditions'
        // Add at least 5 weather conditions

        // Print the entire list and its size

        // Print the second element (index 1)

        // Update the last element to "thunderstorm" using set()

        // Print the updated list

        // Create an ArrayList<Double> called 'rainfall'
        // Add at least 4 decimal rainfall values and print the list
    }
}
