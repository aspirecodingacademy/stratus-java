/*
 * Let's learn about methods with parameters!
 *
 * Parameters let you pass data INTO a method so it can work with different values.
 * In Java, each parameter must have a type.
 *
 * Syntax:
 *   static void methodName(type paramName, type paramName2) {
 *       // use paramName inside here
 *   }
 *
 * Define methods above main(), call them inside main().
 *
 * Run with: java src/chapter3/Exercise3b.java
 */

class Exercise3b {
    static void showCityWeather(String city) {
        System.out.println("The weather in " + city + " is sunny today.");
    }

    static void showTemperature(String city, int temp) {
        System.out.println(city + " has a high of " + temp + " degrees.");
    }

    // Add your own methods here

    public static void main(String[] args) {
        showCityWeather("Houston");
        showCityWeather("Austin");
        showCityWeather("Dallas");

        showTemperature("Houston", 90);
        showTemperature("Seattle", 65);

        /*
         * Notice how the same method gives different output depending on the arguments?
         * That's the power of parameters!
         *
         * Now add your methods above and call them below!
         */

        // Call showForecast for at least 3 different days

        // Call showWeatherAlert for two cities, one stormy and one not
    }
}

/*
 * Methods to add above main:
 *
 * Create a method called 'showForecast' that takes a String day and int temp
 * It should print: "On Monday the high will be 85 degrees."
 *
 * Create a method called 'showWeatherAlert' that takes a String city and boolean isStormy
 * If isStormy is true, print a storm warning. Otherwise print all-clear.
 * (Peek ahead at Chapter 4 if you need help with if/else!)
 */
