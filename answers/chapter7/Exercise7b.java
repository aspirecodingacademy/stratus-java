/*
 * Let's learn more ArrayList methods and iteration!
 */

import java.util.ArrayList;

class Exercise7b {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<String>();
        cities.add("Houston");
        cities.add("Austin");
        cities.add("Dallas");
        cities.add("San Antonio");
        cities.add("El Paso");

        System.out.println("All cities:");
        for (String city : cities) {
            System.out.println("  " + city);
        }

        System.out.println("Has Austin? " + cities.contains("Austin"));
        System.out.println("Has Miami? " + cities.contains("Miami"));

        cities.remove(1);
        System.out.println("After remove: " + cities);

        cities.add(1, "Lubbock");
        System.out.println("After insert: " + cities);

        // Temperature exercises
        ArrayList<Integer> temps = new ArrayList<Integer>();
        temps.add(85);
        temps.add(72);
        temps.add(90);
        temps.add(68);
        temps.add(78);
        temps.add(82);

        // Sum using standard for loop
        int sum = 0;
        for (int i = 0; i < temps.size(); i++) {
            sum += temps.get(i);
        }
        System.out.println("Sum: " + sum);

        // Count above 80 using for-each
        int count = 0;
        for (int t : temps) {
            if (t > 80) count++;
        }
        System.out.println("Above 80: " + count);

        System.out.println("Contains 72? " + temps.contains(72));

        temps.remove(0);
        System.out.println("After remove index 0: " + temps);

        temps.add(0, 95);
        System.out.println("After add 95 at start: " + temps);

        for (int t : temps) {
            if (t >= 80) {
                System.out.println(t + " is hot");
            } else {
                System.out.println(t + " is cool");
            }
        }
    }
}
