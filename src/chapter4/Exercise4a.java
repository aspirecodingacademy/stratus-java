/*
 * Let's learn about conditionals - making decisions in code!
 *
 * An if/else statement runs different code based on a condition.
 * The condition must evaluate to true or false.
 *
 * Comparison operators:
 *   ==  equal to      !=  not equal to
 *   >   greater than  <   less than
 *   >=  greater or equal  <=  less or equal
 *
 * Syntax:
 *   if (condition) {
 *       // runs if true
 *   } else {
 *       // runs if false
 *   }
 *
 * Run with: java src/chapter4/Exercise4a.java
 */

class Exercise4a {
    public static void main(String[] args) {
        int temperature = 85;

        if (temperature > 80) {
            System.out.println("It's hot today! Stay hydrated.");
        } else {
            System.out.println("The temperature is comfortable.");
        }

        boolean isRaining = false;

        if (isRaining) {
            System.out.println("Bring an umbrella!");
        } else {
            System.out.println("No umbrella needed today.");
        }

        /*
         * Try changing the values of temperature and isRaining and re-run.
         * Watch how the output changes!
         *
         * Now add your own conditionals below!
         */

        // Create an int variable called 'humidity' with a value (0-100)
        // If humidity is greater than 70, print "It feels muggy outside."
        // Otherwise print "The air feels comfortable."

        // Create an int variable called 'windSpeed'
        // If windSpeed is greater than 30, print "It's very windy - hold onto your hat!"
        // Otherwise print "Winds are calm today."

        // Create a boolean called 'isSunny'
        // If isSunny is true, print a message about sunscreen
        // If isSunny is false, print a message about clouds
    }
}
