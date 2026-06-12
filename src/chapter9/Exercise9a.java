/*
 * Let's learn about 2D arrays!
 *
 * A 2D array is an array of arrays - think of it as a grid or table.
 * This is a guaranteed AP CS A topic, often used for grids and spreadsheets.
 *
 * Creating a 2D array:
 *   int[][] grid = new int[rows][cols];     // empty grid
 *   int[][] grid = {{1, 2, 3},              // grid literal
 *                   {4, 5, 6}};
 *
 * Accessing: grid[row][col]   -- ROW first, then COLUMN!
 * Number of rows:    grid.length
 * Number of columns: grid[0].length
 *
 * Run with: java src/chapter9/Exercise9a.java
 */

class Exercise9a {
    public static void main(String[] args) {
        // 3 cities (rows) x 7 days (columns) of temperatures
        int[][] weeklyTemps = {
            {85, 88, 82, 90, 87, 84, 86},   // Houston
            {62, 65, 60, 68, 70, 64, 63},   // Seattle
            {75, 78, 80, 72, 74, 76, 77}    // Denver
        };

        System.out.println("Rows (cities): " + weeklyTemps.length);
        System.out.println("Cols (days): " + weeklyTemps[0].length);

        // Access: row 0 = Houston, col 3 = Thursday
        System.out.println("Houston Thursday: " + weeklyTemps[0][3]);
        System.out.println("Seattle Monday: " + weeklyTemps[1][0]);

        // Modify an element
        weeklyTemps[2][2] = 99;
        System.out.println("Denver Wednesday: " + weeklyTemps[2][2]);

        /*
         * ROW first, COLUMN second!
         * Row 0 = first row. Col 0 = first column.
         *
         * Now try the exercises below!
         */

        // Create a 2D int array called 'grid' with 4 rows and 3 columns (any values)

        // Print the number of rows and columns

        // Print the element at row 2, column 1

        // Print the last element in the last row

        // Change the element at row 0, column 0 to 999 and print it

        // Create a 2D String array called 'schedule' with 3 rows and 2 columns
        // Each row = a day; col 0 = morning condition, col 1 = afternoon condition
        // Print the afternoon condition for day 2 (row 1, col 1)
    }
}
