/*
 * Let's learn about methods that return values!
 *
 * So far all methods were void - they did something but gave nothing back.
 * Methods can also RETURN a value using the 'return' keyword.
 * Replace 'void' with the return type.
 *
 * Syntax:
 *   static returnType methodName(parameters) {
 *       return value;
 *   }
 *
 * Define methods above main(), call them inside main().
 *
 * Run with: java src/chapter3/Exercise3c.java
 */

class Exercise3c {
    static double average(int a, int b, int c) {
        return (double)(a + b + c) / 3;
    }

    static String describeTemp(int temp) {
        if (temp >= 90) return "hot";
        if (temp >= 70) return "warm";
        return "cold";
    }

    // Add your own methods here

    public static void main(String[] args) {
        double avg = average(75, 82, 79);
        System.out.println("Average temperature: " + avg);

        String description = describeTemp(92);
        System.out.println("It is " + description + " today.");

        // You can also use the return value directly without storing it
        System.out.println("Average: " + average(68, 71, 74));

        /*
         * Notice how the method GIVES BACK a value you can store or use directly?
         *
         * Now add your methods above and call them below!
         */

        // Call celsiusToFahrenheit for 0, 20, 37, and 100 degrees Celsius and print results

        // Call maxTemp with a few pairs of temperatures and print results

        // Call formatWeather for 3 cities and print each result
    }
}

/*
 * Methods to add above main:
 *
 * Create a method called 'celsiusToFahrenheit' that takes a double celsius parameter
 * and returns the Fahrenheit value. Formula: (celsius * 9.0 / 5.0) + 32
 * Return type: double
 *
 * Create a method called 'maxTemp' that takes two int parameters and returns the larger one
 * Return type: int
 *
 * Create a method called 'formatWeather' that takes a String city and int temp
 * and returns a formatted String like "Houston: 85 degrees"
 * Return type: String
 */
