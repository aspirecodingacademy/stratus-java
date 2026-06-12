/*
 * Let's learn to iterate over 2D arrays!
 */

class Exercise9b {
    public static void main(String[] args) {
        int[][] weeklyTemps = {
            {85, 88, 82, 90, 87},
            {62, 65, 60, 68, 70},
            {75, 78, 80, 72, 74}
        };

        String[] cityNames = {"Houston", "Seattle", "Denver"};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri"};

        System.out.print("      ");
        for (String day : days) {
            System.out.printf("%-6s", day);
        }
        System.out.println();

        for (int row = 0; row < weeklyTemps.length; row++) {
            System.out.printf("%-8s", cityNames[row]);
            for (int col = 0; col < weeklyTemps[row].length; col++) {
                System.out.printf("%-6d", weeklyTemps[row][col]);
            }
            System.out.println();
        }

        // Average per city (row)
        for (int row = 0; row < weeklyTemps.length; row++) {
            int sum = 0;
            for (int col = 0; col < weeklyTemps[row].length; col++) {
                sum += weeklyTemps[row][col];
            }
            double avg = (double) sum / weeklyTemps[row].length;
            System.out.println(cityNames[row] + " avg: " + avg);
        }

        // Overall maximum
        int maxVal = weeklyTemps[0][0];
        int maxRow = 0;
        int maxCol = 0;
        for (int row = 0; row < weeklyTemps.length; row++) {
            for (int col = 0; col < weeklyTemps[row].length; col++) {
                if (weeklyTemps[row][col] > maxVal) {
                    maxVal = weeklyTemps[row][col];
                    maxRow = row;
                    maxCol = col;
                }
            }
        }
        System.out.println("Max: " + maxVal + " at row " + maxRow + ", col " + maxCol);

        // Average per day (column)
        for (int col = 0; col < weeklyTemps[0].length; col++) {
            int sum = 0;
            for (int row = 0; row < weeklyTemps.length; row++) {
                sum += weeklyTemps[row][col];
            }
            double avg = (double) sum / weeklyTemps.length;
            System.out.println(days[col] + " avg: " + avg);
        }

        // Multiplication table using nested loops
        int[][] mulTable = new int[3][3];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                mulTable[row][col] = (row + 1) * (col + 1);
            }
        }
        for (int[] row : mulTable) {
            for (int val : row) {
                System.out.printf("%-4d", val);
            }
            System.out.println();
        }
    }
}
