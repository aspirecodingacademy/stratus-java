/*
 * Let's learn about arithmetic with variables!
 *
 * Java arithmetic operators:
 *   +   addition
 *   -   subtraction
 *   *   multiplication
 *   /   division
 *   %   modulo (remainder after division)
 *
 * IMPORTANT: dividing two ints gives an int result (decimal part dropped!).
 * To keep the decimal, cast one value to double: (double) total / 3
 *
 * Run with: java src/chapter1/Exercise1b.java
 */

class Exercise1b {
    public static void main(String[] args) {
        int monday = 75;
        int tuesday = 78;
        int wednesday = 72;

        int total = monday + tuesday + wednesday;
        System.out.println("Total: " + total);

        // Integer division - decimal part is dropped!
        int avgInt = total / 3;
        System.out.println("Average (int): " + avgInt);

        // Cast to double first to keep the decimal
        double avgDouble = (double) total / 3;
        System.out.println("Average (double): " + avgDouble);

        /*
         * Try changing the temperatures and re-run.
         * Make sure you understand why int vs double division gives different results!
         *
         * Now try the exercises below!
         */

        // Create int variables for 5 days of high temperatures

        // Calculate and print the sum of all 5 temperatures

        // Calculate and print the average as a double

        // Calculate and print the difference between the highest and lowest day

        // Print the result of dividing 100 by 3 as both an int and as a double
        // Write a comment explaining why the two results are different

        // Use % (modulo) to find the remainder of 17 divided by 5, then print it
    }
}
