/*
 * Let's learn about for loops!
 *
 * A loop repeats code without writing it over and over.
 * A 'for' loop is best when you know exactly how many times to repeat.
 *
 * Syntax:
 *   for (start; condition; update) {
 *       // code to repeat
 *   }
 *
 *   start     - runs once at the beginning:   int i = 0
 *   condition - loop continues while true:    i < 5
 *   update    - runs after each iteration:    i++  (adds 1)
 *
 * Run with: java src/chapter5/Exercise5a.java
 */

class Exercise5a {
    public static void main(String[] args) {
        // Print days 1 through 5
        for (int i = 1; i <= 5; i++) {
            System.out.println("Day " + i);
        }

        System.out.println("---");

        // Count down from 5 to 1 (i-- subtracts 1 each time)
        for (int i = 5; i >= 1; i--) {
            System.out.println("Countdown: " + i);
        }

        System.out.println("---");

        // Use the loop variable in a calculation
        for (int day = 1; day <= 7; day++) {
            int temp = 70 + day * 2;
            System.out.println("Day " + day + ": " + temp + " degrees");
        }

        /*
         * Trace through the first loop manually:
         * i starts at 1, prints Day 1, then i becomes 2, prints Day 2, etc.
         * Loop ends when i > 5.
         *
         * Now try the exercises below!
         */

        // Write a for loop that prints the numbers 1 through 10

        // Write a for loop that prints only even numbers from 2 to 20
        // Hint: start at 2 and use i += 2 as the update

        // Write a for loop that calculates the sum of numbers from 1 to 100
        // Hint: create an int sum = 0 before the loop, then add i each iteration
        // Print the sum after the loop

        // Write a for loop that prints a 7-day forecast starting at 75 degrees
        // Decrease by 3 each day: "Day 1: 75 degrees", "Day 2: 72 degrees", etc.
    }
}
