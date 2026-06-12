/*
 * Let's learn about 2D arrays!
 */

class Exercise9a {
    public static void main(String[] args) {
        int[][] weeklyTemps = {
            {85, 88, 82, 90, 87, 84, 86},
            {62, 65, 60, 68, 70, 64, 63},
            {75, 78, 80, 72, 74, 76, 77}
        };

        System.out.println("Rows: " + weeklyTemps.length);
        System.out.println("Cols: " + weeklyTemps[0].length);
        System.out.println("Houston Thursday: " + weeklyTemps[0][3]);
        System.out.println("Seattle Monday: " + weeklyTemps[1][0]);
        weeklyTemps[2][2] = 99;
        System.out.println("Denver Wednesday: " + weeklyTemps[2][2]);

        // 4x3 grid
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9},
            {10, 11, 12}
        };
        System.out.println("Rows: " + grid.length);
        System.out.println("Cols: " + grid[0].length);
        System.out.println("Row 2, Col 1: " + grid[2][1]);
        System.out.println("Last element: " + grid[grid.length - 1][grid[0].length - 1]);

        grid[0][0] = 999;
        System.out.println("Updated [0][0]: " + grid[0][0]);

        // Schedule
        String[][] schedule = {
            {"sunny", "cloudy"},
            {"rainy", "sunny"},
            {"cloudy", "foggy"}
        };
        System.out.println("Day 2 afternoon: " + schedule[1][1]);
    }
}
