/*
 * Let's learn more array techniques!
 */

class Exercise6c {
    static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }
        return max;
    }

    static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
        }
        return min;
    }

    static double average(int[] arr) {
        int sum = 0;
        for (int v : arr) sum += v;
        return (double) sum / arr.length;
    }

    static int countAbove(int[] arr, int threshold) {
        int count = 0;
        for (int v : arr) {
            if (v > threshold) count++;
        }
        return count;
    }

    static boolean allPositive(int[] arr) {
        for (int v : arr) {
            if (v <= 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int[] temps = {75, 88, 62, 91, 70, 55, 83};

        System.out.println("Max: " + findMax(temps));
        System.out.println("Min: " + findMin(temps));

        System.out.print("Reversed: ");
        for (int i = temps.length - 1; i >= 0; i--) {
            System.out.print(temps[i] + " ");
        }
        System.out.println();

        // Readings array
        int[] readings = {82, 75, 90, 68, 77, 85, 71, 93};

        System.out.println("Average: " + average(readings));
        System.out.println("Count above 75: " + countAbove(readings, 75));

        int[] positive = {5, 10, 3, 8};
        int[] hasNegative = {5, -2, 3, 8};
        System.out.println("All positive (positive): " + allPositive(positive));
        System.out.println("All positive (hasNegative): " + allPositive(hasNegative));

        // Swap first and last
        System.out.print("Before swap: ");
        for (int v : readings) System.out.print(v + " ");
        System.out.println();

        int temp = readings[0];
        readings[0] = readings[readings.length - 1];
        readings[readings.length - 1] = temp;

        System.out.print("After swap: ");
        for (int v : readings) System.out.print(v + " ");
        System.out.println();
    }
}
