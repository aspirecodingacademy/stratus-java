/*
 * Let's learn about boolean expressions and logical operators!
 *
 * Combine multiple conditions with:
 *   &&  AND - both sides must be true
 *   ||  OR  - at least one side must be true
 *   !   NOT - flips true to false and false to true
 *
 * Examples:
 *   temperature > 80 && isHumid   -> true only if BOTH are true
 *   isRaining || isSnowing         -> true if EITHER is true
 *   !isSunny                       -> true when isSunny is false
 *
 * Run with: java src/chapter4/Exercise4c.java
 */

class Exercise4c {
    public static void main(String[] args) {
        int temperature = 88;
        boolean isHumid = true;
        boolean isRaining = false;
        boolean isSunny = true;

        // AND: both must be true
        if (temperature > 80 && isHumid) {
            System.out.println("Hot and humid - feels like a sauna!");
        }

        // OR: either can be true
        if (isRaining || temperature < 50) {
            System.out.println("You might want to stay inside.");
        } else {
            System.out.println("Great day to be outside!");
        }

        // NOT: flips the boolean
        if (!isRaining) {
            System.out.println("No rain today.");
        }

        // Combining all three
        if (isSunny && !isRaining && temperature > 70) {
            System.out.println("Perfect day for outdoor activities!");
        }

        /*
         * Try changing the variable values and trace each condition manually
         * before running. This builds the mental model you need for the exam!
         *
         * Now add your own boolean expressions below!
         */

        // Create variables: int temperature (reuse above), boolean isWindy, boolean isCloudy

        // Write a condition for a "beach day":
        // beach day = temperature >= 80 AND isSunny AND NOT isWindy
        // Print "Beach day!" or "Not a beach day."

        // Create an int windSpeed variable
        // Write a condition for a "storm warning":
        // storm warning = temperature < 32 OR windSpeed > 50
        // Print the appropriate message

        // Write a condition that prints "Weather advisory" if ANY of these are true:
        // temperature > 100, temperature < 20, or windSpeed > 60

        // Write a condition using ! (NOT) that prints "UV protection needed"
        // only when it is NOT cloudy (use your isCloudy variable)
    }
}
