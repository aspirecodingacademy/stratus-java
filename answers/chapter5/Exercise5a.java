/*
 * Let's learn about for loops!
 */

class Exercise5a {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Day " + i);
        }

        System.out.println("---");

        for (int i = 5; i >= 1; i--) {
            System.out.println("Countdown: " + i);
        }

        System.out.println("---");

        for (int day = 1; day <= 7; day++) {
            int temp = 70 + day * 2;
            System.out.println("Day " + day + ": " + temp + " degrees");
        }

        // Print numbers 1 through 10
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        // Print even numbers from 2 to 20
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
        }

        // Sum of 1 to 100
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("Sum 1 to 100: " + sum);

        // 7-day forecast starting at 75, decreasing by 3
        int temp = 75;
        for (int day = 1; day <= 7; day++) {
            System.out.println("Day " + day + ": " + temp + " degrees");
            temp -= 3;
        }
    }
}
