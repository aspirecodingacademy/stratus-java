/*
 * Let's learn about else if chains!
 *
 * When you have more than two cases, chain conditions with 'else if'.
 * Java checks from top to bottom and runs the FIRST true block only.
 *
 * Syntax:
 *   if (condition1) {
 *       ...
 *   } else if (condition2) {
 *       ...
 *   } else if (condition3) {
 *       ...
 *   } else {
 *       // all conditions above were false
 *   }
 *
 * Run with: java src/chapter4/Exercise4b.java
 */

class Exercise4b {
    public static void main(String[] args) {
        int temperature = 78;

        if (temperature >= 90) {
            System.out.println("Extreme heat warning!");
        } else if (temperature >= 80) {
            System.out.println("Hot day - great for the beach.");
        } else if (temperature >= 65) {
            System.out.println("Perfect weather for a walk.");
        } else if (temperature >= 50) {
            System.out.println("A bit chilly - grab a light jacket.");
        } else {
            System.out.println("Cold day - bundle up!");
        }

        /*
         * Change temperature to: 100, 85, 70, 55, 30 and re-run each time.
         * Make sure you understand why only ONE message prints each time.
         *
         * Now add your own else if chains below!
         */

        // Create an int variable called 'humidity'
        // Classify it:
        //   0-30:   "Low humidity - great air quality"
        //   31-60:  "Comfortable humidity"
        //   61-80:  "Moderately humid"
        //   81-100: "Very humid - feels muggy"

        // Create an int variable called 'windSpeed' (in mph)
        // Classify it:
        //   0-5:  "Calm"
        //   6-15: "Light breeze"
        //   16-30: "Moderate wind"
        //   31-50: "Strong wind - use caution"
        //   51+:  "Dangerous winds!"

        // Create an int variable called 'uvIndex' (0-11+)
        // 0-2: "Low UV - no protection needed"
        // 3-5: "Moderate UV - wear sunscreen"
        // 6-7: "High UV - seek shade midday"
        // 8+:  "Very high UV - stay inside!"
    }
}
