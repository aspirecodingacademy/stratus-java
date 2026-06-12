/*
 * Let's learn about while loops!
 *
 * A 'while' loop repeats as long as a condition is true.
 * Use it when you don't know in advance how many times to loop.
 *
 * Syntax:
 *   while (condition) {
 *       // code to repeat
 *       // something here must eventually make the condition false!
 *   }
 *
 * WARNING: if the condition never becomes false, you have an infinite loop!
 * Always make sure your loop will eventually stop.
 *
 * Run with: java src/chapter5/Exercise5b.java
 */

class Exercise5b {
    public static void main(String[] args) {
        int temperature = 90;

        // Keep cooling down until comfortable
        while (temperature > 72) {
            System.out.println("Temperature: " + temperature + " - still too hot.");
            temperature -= 3;
        }
        System.out.println("Temperature: " + temperature + " - comfortable now!");

        System.out.println("---");

        // Counting with while (same result as for, different style)
        int count = 1;
        while (count <= 5) {
            System.out.println("Count: " + count);
            count++;  // MUST update count or this loops forever!
        }

        /*
         * Notice you must manually update the variable (temperature -= 3, count++)
         * or the loop will run forever!
         *
         * Now try the exercises below!
         */

        // Use a while loop to count up from 1 to 10, printing each number

        // Use a while loop to simulate filling a rain gauge
        // Start at 0 inches, add 0.25 each "hour", stop when it reaches or exceeds 2 inches
        // Print the level after each addition

        // Use a while loop starting at temperature = 32, adding 5 each step
        // Stop when temperature exceeds 100
        // Print each temperature value and track how many steps it took
        // Print the step count after the loop

        // Use a while loop to find the first power of 2 greater than 1000
        // Start at 1 and keep doubling: 1, 2, 4, 8, 16...
        // Print the final value
    }
}
