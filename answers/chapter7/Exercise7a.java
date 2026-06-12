/*
 * Let's learn about ArrayList!
 */

import java.util.ArrayList;

class Exercise7a {
    public static void main(String[] args) {
        ArrayList<Integer> temperatures = new ArrayList<Integer>();

        temperatures.add(75);
        temperatures.add(78);
        temperatures.add(72);
        temperatures.add(80);

        System.out.println("Temperatures: " + temperatures);
        System.out.println("Size: " + temperatures.size());
        System.out.println("First: " + temperatures.get(0));
        System.out.println("Last: " + temperatures.get(temperatures.size() - 1));

        temperatures.set(2, 85);
        System.out.println("After update: " + temperatures);

        ArrayList<String> cities = new ArrayList<String>();
        cities.add("Houston");
        cities.add("Austin");
        cities.add("Dallas");
        System.out.println("Cities: " + cities);

        // Conditions list
        ArrayList<String> conditions = new ArrayList<String>();
        conditions.add("sunny");
        conditions.add("cloudy");
        conditions.add("rainy");
        conditions.add("windy");
        conditions.add("foggy");

        System.out.println("Conditions: " + conditions);
        System.out.println("Size: " + conditions.size());
        System.out.println("Second: " + conditions.get(1));

        conditions.set(conditions.size() - 1, "thunderstorm");
        System.out.println("Updated: " + conditions);

        // Rainfall list
        ArrayList<Double> rainfall = new ArrayList<Double>();
        rainfall.add(1.2);
        rainfall.add(0.5);
        rainfall.add(2.3);
        rainfall.add(0.0);
        System.out.println("Rainfall: " + rainfall);
    }
}
