/*
 * Let's explore more ways to print in Java!
 *
 * Two ways to print:
 *   System.out.println() - prints text and moves to the NEXT line
 *   System.out.print()   - prints text and STAYS on the same line
 *
 * Special characters inside text:
 *   \n  - newline (moves to the next line)
 *   \t  - tab (adds a big space, useful for alignment)
 *
 * Run with: java src/chapter0/Exercise0b.java
 */

class Exercise0b {
    public static void main(String[] args) {
        System.out.println("Monday: Sunny");
        System.out.println("Tuesday: Rainy");

        // Using \n inside a single println to add multiple lines
        System.out.println("Week 1\nWeek 2\nWeek 3");

        // Using \t to line up columns
        System.out.println("City\t\tWeather");
        System.out.println("Houston\t\tSunny");
        System.out.println("Seattle\t\tRainy");

        /*
         * Notice how \n creates a new line inside one println?
         * And how \t aligns the columns?
         *
         * Now try the exercises below!
         */

        // Print your name and your city on separate lines using two println statements

        // Use a single println with \n to print three seasons on separate lines

        // Use \t to print a two-column table with at least 3 rows (any data you like)

        // Use System.out.print (without "ln") to print "Hello " and "World!" on the SAME line
    }
}
