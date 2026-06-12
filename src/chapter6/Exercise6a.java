/*
 * Let's learn about arrays!
 *
 * An array stores multiple values of the SAME type in one variable.
 * Unlike Python lists, Java arrays have a FIXED SIZE that cannot change.
 *
 * Creating arrays:
 *   int[] temps = {75, 78, 72, 80, 76};   // array literal
 *   int[] temps = new int[5];              // empty array of size 5
 *
 * Access elements with [index]. Indexes start at 0.
 * Last element is at index array.length - 1.
 *
 * This is a major AP CS A topic!
 *
 * Run with: java src/chapter6/Exercise6a.java
 */

class Exercise6a {
    public static void main(String[] args) {
        int[] weeklyTemps = {75, 78, 72, 80, 76, 74, 71};

        System.out.println("First: " + weeklyTemps[0]);
        System.out.println("Fourth: " + weeklyTemps[3]);
        System.out.println("Last: " + weeklyTemps[weeklyTemps.length - 1]);
        System.out.println("Length: " + weeklyTemps.length);

        // Modify an element
        weeklyTemps[2] = 85;
        System.out.println("Wednesday updated to: " + weeklyTemps[2]);

        // String array
        String[] cities = {"Houston", "Austin", "Dallas", "San Antonio"};
        System.out.println("First city: " + cities[0]);
        System.out.println("Last city: " + cities[cities.length - 1]);

        /*
         * Remember: accessing an index < 0 or >= length causes
         * ArrayIndexOutOfBoundsException - a very common bug!
         *
         * Now try the exercises below!
         */

        // Create a double array called 'rainfall' with 5 rainfall values (in inches)

        // Print the first and last rainfall values

        // Print the length of your array

        // Create an int array called 'highTemps' with 7 values for a week

        // Print the temperature at index 3

        // Change the temperature at index 0 to 99 and print it

        // Create a String array called 'conditions' with 5 weather conditions
        // Print the second and second-to-last conditions
    }
}
