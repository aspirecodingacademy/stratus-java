/*
 * Let's learn about variables and data types!
 *
 * A variable is a container for a value. In Java, every variable has a TYPE.
 *
 * Java's most common primitive types:
 *   int     - whole numbers (e.g., 75, -10, 0)
 *   double  - decimal numbers (e.g., 72.5, 98.6)
 *   boolean - true or false only
 *
 * To create a variable: type name = value;
 * This is different from Python where you just write: temperature = 75
 *
 * Run with: java src/chapter1/Exercise1a.java
 */

class Exercise1a {
    public static void main(String[] args) {
        int temperature = 75;
        System.out.println(temperature);

        double exactTemperature = 75.3;
        System.out.println(exactTemperature);

        boolean isRaining = false;
        System.out.println(isRaining);

        /*
         * Notice each variable has a type before its name?
         * Java requires this - it's called "static typing."
         *
         * Now add your own variables below!
         */

        // Create an int variable called 'humidity' with a value between 0 and 100

        // Print your humidity variable

        // Create a double variable called 'windSpeed' with a decimal value

        // Print your windSpeed variable

        // Create a boolean variable called 'isSunny' set to true

        // Print your isSunny variable

        // Create an int variable called 'highTemp' and an int variable called 'lowTemp'
        // Set them to realistic temperature values for your city

        // Print both variables
    }
}
