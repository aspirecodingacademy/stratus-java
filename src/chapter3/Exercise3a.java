/*
 * Let's learn how to create and use methods!
 *
 * Methods are like recipes - instructions you can reuse over and over.
 * In Java, methods belong to a class and must declare a return type.
 *
 * A void method does not return any value - it just does something (like print).
 * The keyword 'static' is required here because we're calling the method from main.
 * You'll learn why in Chapter 8.
 *
 * Syntax:
 *   static void methodName() {
 *       // code to run
 *   }
 *
 * Define methods ABOVE main(), call them INSIDE main().
 *
 * Run with: java src/chapter3/Exercise3a.java
 */

class Exercise3a {
    static void showWeather() {
        System.out.println("Today's weather is beautiful!");
    }

    // Add your own methods here, above main

    public static void main(String[] args) {
        showWeather();
        showWeather();  // You can call a method as many times as you want!

        /*
         * Notice how we define the method OUTSIDE of main, but CALL it INSIDE main?
         * Methods help you avoid repeating code.
         *
         * Now add your own methods above, and call them below!
         */

        // Call your showTemperature method here

        // Call your showForecast method here

        // Call your showSeason method here
    }
}

/*
 * Instructions for methods to add above main:
 *
 * Create a method called 'showTemperature' that prints a temperature message
 *
 * Create a method called 'showForecast' that prints tomorrow's expected weather
 *
 * Create a method called 'showSeason' that prints what season it is and typical weather
 */
