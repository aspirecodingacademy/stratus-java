/*
 * Let's learn about encapsulation - a core OOP principle!
 *
 * In real Java (and on AP CS A), fields are marked 'private' so outside code
 * cannot change them directly. You provide 'public' methods to read/update them.
 *
 *   private - only code INSIDE this class can access it
 *   public  - any code can access it
 *
 * Getter: returns a field value (typically named getFieldName)
 * Setter: updates a field value (typically named setFieldName)
 *
 * This pattern is heavily tested on AP CS A.
 *
 * Add methods to Forecast above, add code to main below.
 *
 * Run with: java src/chapter8/Exercise8b.java
 */

import java.util.ArrayList;

class Forecast {
    private String city;
    private int highTemp;
    private int lowTemp;
    private String condition;

    Forecast(String city, int highTemp, int lowTemp, String condition) {
        this.city = city;
        this.highTemp = highTemp;
        this.lowTemp = lowTemp;
        this.condition = condition;
    }

    // Getters
    public String getCity() { return city; }
    public int getHighTemp() { return highTemp; }
    public int getLowTemp() { return lowTemp; }
    public String getCondition() { return condition; }

    // Setter with validation - only allow realistic temperatures
    public void setHighTemp(int temp) {
        if (temp >= -50 && temp <= 150) {
            highTemp = temp;
        }
    }

    public int getRange() {
        return highTemp - lowTemp;
    }

    public String getSummary() {
        return city + ": High " + highTemp + ", Low " + lowTemp + ", " + condition;
    }

    // Add your new methods here

}

class Exercise8b {
    public static void main(String[] args) {
        Forecast f1 = new Forecast("Houston", 92, 74, "sunny");
        Forecast f2 = new Forecast("Denver", 68, 45, "cloudy");

        System.out.println(f1.getSummary());
        System.out.println(f2.getSummary());
        System.out.println("Houston range: " + f1.getRange() + " degrees");

        // Access via getters
        System.out.println("City: " + f1.getCity());
        System.out.println("High: " + f1.getHighTemp());

        // Update via setter (with built-in validation)
        f1.setHighTemp(95);
        System.out.println("Updated: " + f1.getSummary());

        // This would NOT compile because city is private:
        // f1.city = "New City";   // <-- uncomment to see the error!

        /*
         * Now add methods to Forecast above and call them below!
         */

        // Add a method 'isFreezing' that returns true if lowTemp < 32
        // Create a Forecast for a winter city with lowTemp below 32
        // Call isFreezing() and print the result for all forecasts

        // Add a method 'toUpperCity' that returns the city name in uppercase
        // Call it and print the result for all forecast objects

        // Create an ArrayList<Forecast> called 'weeklyForecast'
        // Add at least 4 Forecast objects
        // Use a for-each loop to print each forecast's getSummary()

        // Find and print the Forecast with the highest highTemp from your ArrayList
    }
}
