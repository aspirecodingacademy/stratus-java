/*
 * Let's learn common array algorithms!
 *
 * These patterns appear constantly on AP CS A and are worth memorizing:
 *   - Find max/min
 *   - Reverse traversal
 *   - Count/filter elements
 *   - Swap two elements
 *
 * The methods below take arrays as parameters - arrays are passed by reference,
 * meaning the method sees the actual array (not a copy).
 *
 * Run with: java src/chapter6/Exercise6c.java
 */

class Exercise6c {
    static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    // Add your own methods here

    public static void main(String[] args) {
        int[] temps = {75, 88, 62, 91, 70, 55, 83};

        System.out.println("Max: " + findMax(temps));
        System.out.println("Min: " + findMin(temps));

        // Reverse traversal (without creating a new array)
        System.out.print("Reversed: ");
        for (int i = temps.length - 1; i >= 0; i--) {
            System.out.print(temps[i] + " ");
        }
        System.out.println();

        /*
         * Now add your methods above and try the exercises below!
         */

        // Create an int array called 'readings' with at least 8 values

        // Write a method 'average' that takes an int array and returns the average as a double
        // Call it and print the result

        // Write a method 'countAbove' that takes an int array and an int threshold
        // Return how many elements are strictly greater than the threshold
        // Call it with threshold = 75 and print the result

        // Write a method 'allPositive' that takes an int array
        // Return true if every element is > 0, false otherwise
        // Test it with two arrays: one all positive, one with a negative value

        // In main, swap the first and last elements of 'readings'
        // Print the array before and after the swap
        // Hint: int temp = arr[0]; arr[0] = arr[last]; arr[last] = temp;
    }
}
