/*
 * Let's learn to iterate over arrays!
 */

class Exercise6b {
    public static void main(String[] args) {
        int[] temps = {75, 78, 72, 80, 76, 74, 71};

        System.out.println("Using standard for loop:");
        for (int i = 0; i < temps.length; i++) {
            System.out.println("Day " + (i + 1) + ": " + temps[i] + " degrees");
        }

        System.out.println("---");

        System.out.println("Using for-each loop:");
        for (int temp : temps) {
            System.out.println(temp + " degrees");
        }

        // Six temperatures
        int[] readings = {82, 75, 90, 68, 77, 85};

        // For-each loop
        for (int r : readings) {
            System.out.println(r);
        }

        // Standard for loop with day number
        for (int i = 0; i < readings.length; i++) {
            System.out.println("Day " + (i + 1) + ": " + readings[i]);
        }

        // Sum
        int sum = 0;
        for (int i = 0; i < readings.length; i++) {
            sum += readings[i];
        }
        System.out.println("Sum: " + sum);

        // Maximum
        int max = readings[0];
        for (int i = 1; i < readings.length; i++) {
            if (readings[i] > max) {
                max = readings[i];
            }
        }
        System.out.println("Max: " + max);

        // Count above 75
        int count = 0;
        for (int i = 0; i < readings.length; i++) {
            if (readings[i] > 75) {
                count++;
            }
        }
        System.out.println("Above 75: " + count);
    }
}
