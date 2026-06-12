/*
 * Let's learn about arrays!
 */

class Exercise6a {
    public static void main(String[] args) {
        int[] weeklyTemps = {75, 78, 72, 80, 76, 74, 71};

        System.out.println(weeklyTemps[0]);
        System.out.println(weeklyTemps[3]);
        System.out.println(weeklyTemps[weeklyTemps.length - 1]);

        System.out.println("Array length: " + weeklyTemps.length);

        weeklyTemps[2] = 85;
        System.out.println("Wednesday updated to: " + weeklyTemps[2]);

        String[] cities = {"Houston", "Austin", "Dallas", "San Antonio"};
        System.out.println("First city: " + cities[0]);
        System.out.println("Last city: " + cities[cities.length - 1]);

        // Rainfall array
        double[] rainfall = {1.2, 0.5, 2.3, 0.0, 0.8};
        System.out.println("First rainfall: " + rainfall[0]);
        System.out.println("Last rainfall: " + rainfall[rainfall.length - 1]);
        System.out.println("Rainfall length: " + rainfall.length);

        // High temps array
        int[] highTemps = {85, 88, 79, 92, 87, 83, 80};
        System.out.println("Day 4 temp: " + highTemps[3]);
        highTemps[0] = 99;
        System.out.println("Updated day 1: " + highTemps[0]);

        // Conditions array
        String[] conditions = {"sunny", "cloudy", "rainy", "windy", "foggy"};
        System.out.println("Second condition: " + conditions[1]);
        System.out.println("Second-to-last: " + conditions[conditions.length - 2]);
    }
}
