/*
 * Let's learn to iterate over 2D arrays!
 *
 * To visit every element use NESTED loops: outer loop for rows, inner for columns.
 *
 *   for (int row = 0; row < grid.length; row++) {
 *       for (int col = 0; col < grid[row].length; col++) {
 *           // grid[row][col] is the current element
 *       }
 *   }
 *
 * Or nested for-each:
 *   for (int[] row : grid) {
 *       for (int val : row) { ... }
 *   }
 *
 * Nested loops on 2D arrays are a very common AP CS A free response pattern!
 *
 * Run with: java src/chapter9/Exercise9b.java
 */

class Exercise9b {
    public static void main(String[] args) {
        int[][] weeklyTemps = {
            {85, 88, 82, 90, 87},   // Houston Mon-Fri
            {62, 65, 60, 68, 70},   // Seattle Mon-Fri
            {75, 78, 80, 72, 74}    // Denver Mon-Fri
        };

        String[] cityNames = {"Houston", "Seattle", "Denver"};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri"};

        // Print the full grid with labels
        System.out.print("        ");
        for (String day : days) {
            System.out.printf("%-6s", day);
        }
        System.out.println();

        for (int row = 0; row < weeklyTemps.length; row++) {
            System.out.printf("%-10s", cityNames[row]);
            for (int col = 0; col < weeklyTemps[row].length; col++) {
                System.out.printf("%-6d", weeklyTemps[row][col]);
            }
            System.out.println();
        }

        /*
         * Now try the exercises below using weeklyTemps!
         */

        // Calculate and print the average temperature for each city
        // (average across all 5 days for that row)

        // Find and print the overall maximum temperature in the entire grid
        // Also print which row and column it was found at

        // Calculate and print the average temperature for each DAY (column)
        // across all 3 cities

        // Create a 3x3 2D int array and fill it as a multiplication table using nested loops:
        //   1 2 3
        //   2 4 6
        //   3 6 9
        // Hint: grid[row][col] = (row + 1) * (col + 1)
        // Then print it using nested loops
    }
}
