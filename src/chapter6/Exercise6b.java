/*
 * Let's learn to iterate over arrays!
 *
 * Two ways to loop through an array:
 *
 * 1. Standard for loop (use when you need the index):
 *    for (int i = 0; i < array.length; i++) {
 *        // array[i] is the current element
 *    }
 *
 * 2. For-each loop (simpler when you only need the value):
 *    for (int value : array) {
 *        // value is the current element
 *    }
 *
 * This is a guaranteed topic on AP CS A!
 *
 * Run with: java src/chapter6/Exercise6b.java
 */

class Exercise6b {
    public static void main(String[] args) {
        int[] temps = {75, 78, 72, 80, 76, 74, 71};

        // Standard for loop - you know which day (index) you're on
        System.out.println("Standard for loop:");
        for (int i = 0; i < temps.length; i++) {
            System.out.println("Day " + (i + 1) + ": " + temps[i] + " degrees");
        }

        System.out.println("---");

        // For-each loop - simpler, but no index
        System.out.println("For-each loop:");
        for (int temp : temps) {
            System.out.println(temp + " degrees");
        }

        /*
         * Use for-each when index doesn't matter.
         * Use standard for loop when you need "which position" you're at.
         *
         * Now try the exercises below!
         */

        // Create an int array with 6 temperatures

        // Use a for-each loop to print each temperature

        // Use a standard for loop to print each temperature with its day number

        // Use a standard for loop to calculate and print the sum of all temperatures
        // Hint: int sum = 0 before the loop, then sum += temps[i] inside

        // Use a standard for loop to find the maximum temperature and print it
        // Hint: int max = temps[0] before the loop, then compare each element

        // Use a standard for loop to count how many temperatures are above 75
        // Print the count after the loop
    }
}
