/*
 * Let's learn about Strings!
 *
 * In Java, text is stored as a String (capital S - it's a class, not a primitive).
 * Create a String with double quotes: String city = "Houston";
 *
 * Combine Strings with + (concatenation).
 * When you combine a String with a number using +, Java converts the number to text.
 *
 * Run with: java src/chapter2/Exercise2a.java
 */

class Exercise2a {
    public static void main(String[] args) {
        String city = "Houston";
        String condition = "sunny";

        System.out.println(city);
        System.out.println(condition);

        // Concatenation - joining strings together
        String forecast = city + " is " + condition + " today.";
        System.out.println(forecast);

        // Combining a String with an int
        int temperature = 85;
        System.out.println("The temperature in " + city + " is " + temperature + " degrees.");

        /*
         * Notice how + joins Strings? When one side is a String, Java converts
         * the other side to a String automatically.
         *
         * Now try the exercises below!
         */

        // Create a String variable called 'state' with your state name

        // Print your state variable

        // Create String variables for 'firstName' and 'lastName'
        // Concatenate them into a 'fullName' variable with a space in between

        // Print fullName

        // Create an int variable called 'highTemp' and a String called 'weatherSummary'
        // Set weatherSummary to a sentence that includes the city, state, and highTemp

        // Print weatherSummary

        // Create a String called 'season' and print a sentence using it
    }
}
