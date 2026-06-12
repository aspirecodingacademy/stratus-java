/*
 * Let's learn about while loops!
 */

class Exercise5b {
    public static void main(String[] args) {
        int temperature = 90;

        while (temperature > 72) {
            System.out.println("Temperature: " + temperature + " - still too hot.");
            temperature -= 3;
        }
        System.out.println("Temperature: " + temperature + " - comfortable now!");

        System.out.println("---");

        int count = 1;
        while (count <= 5) {
            System.out.println("Count: " + count);
            count++;
        }

        // Count up from 1 to 10
        int n = 1;
        while (n <= 10) {
            System.out.println(n);
            n++;
        }

        // Rain gauge simulation
        double rainLevel = 0.0;
        int hours = 0;
        while (rainLevel < 2.0) {
            rainLevel += 0.25;
            hours++;
            System.out.println("Hour " + hours + ": " + rainLevel + " inches");
        }

        // Temperature from 32, adding 5 until > 100
        int temp = 32;
        int steps = 0;
        while (temp <= 100) {
            System.out.println(temp);
            temp += 5;
            steps++;
        }
        System.out.println("Steps taken: " + steps);

        // First power of 2 greater than 1000
        int power = 1;
        while (power <= 1000) {
            power *= 2;
        }
        System.out.println("First power of 2 > 1000: " + power);
    }
}
