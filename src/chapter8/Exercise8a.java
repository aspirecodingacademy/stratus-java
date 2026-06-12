/*
 * Let's learn about classes and objects - the heart of AP CS A!
 *
 * A class is a blueprint. An object is an instance of that blueprint.
 * Like a house blueprint vs. an actual house built from it.
 *
 * A class has:
 *   Fields      - data the object stores
 *   Constructor - runs when you create an object (same name as class, no return type)
 *   Methods     - actions the object can perform
 *
 * Create an object: ClassName varName = new ClassName(arguments);
 *
 * This file has two classes: WeatherStation (the blueprint) and Exercise8a (main).
 * Add methods to WeatherStation and add code to main below.
 *
 * Run with: java src/chapter8/Exercise8a.java
 */

class WeatherStation {
    String city;
    int temperature;
    boolean isRaining;

    WeatherStation(String city, int temperature, boolean isRaining) {
        this.city = city;
        this.temperature = temperature;
        this.isRaining = isRaining;
    }

    void printStatus() {
        System.out.println(city + ": " + temperature + " degrees");
        if (isRaining) {
            System.out.println("  Rain is falling in " + city);
        }
    }

    String getCondition() {
        if (temperature >= 90) return "hot";
        if (temperature >= 70) return "warm";
        return "cool";
    }

    // Add your new methods here

}

class Exercise8a {
    public static void main(String[] args) {
        // Create objects using the constructor
        WeatherStation houston = new WeatherStation("Houston", 88, false);
        WeatherStation seattle = new WeatherStation("Seattle", 62, true);

        // Each object has its OWN copy of the fields
        houston.printStatus();
        seattle.printStatus();

        System.out.println(houston.city + " is " + houston.getCondition());
        System.out.println(seattle.city + " is " + seattle.getCondition());

        // Modify a field directly
        houston.temperature = 95;
        System.out.println("Updated: " + houston.city + " is now " + houston.temperature);

        /*
         * Changing houston.temperature does NOT affect seattle.temperature.
         * Each object has its own independent data.
         *
         * Now add methods to WeatherStation above and call them below!
         */

        // Create a third WeatherStation object for a city of your choice
        // Call printStatus() on it

        // Add a method to WeatherStation called 'getRainMessage' that returns:
        //   "Bring an umbrella!" if isRaining is true
        //   "No rain today." if isRaining is false
        // Call getRainMessage() on all three stations and print the results

        // Add a method called 'isComfortable' that returns true if temperature
        // is between 65 and 85 (inclusive) AND NOT raining
        // Test it on all three stations and print the results

        // Create an array of your 3 WeatherStation objects
        // Use a for loop to call printStatus() on each one
    }
}
