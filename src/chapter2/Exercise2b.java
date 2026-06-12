/*
 * Let's learn about String methods!
 *
 * In Java, Strings have built-in methods you call using a dot.
 * These are heavily tested on AP CS A!
 *
 *   str.length()              - number of characters
 *   str.charAt(index)         - character at a position (starts at 0)
 *   str.substring(start)      - everything from 'start' to the end
 *   str.substring(start, end) - characters from 'start' up to (not including) 'end'
 *   str.toUpperCase()         - new String in ALL CAPS
 *   str.toLowerCase()         - new String in all lowercase
 *   str.equals(other)         - true if the two Strings have the same content
 *
 * IMPORTANT: use .equals() to compare Strings, not ==
 *
 * Run with: java src/chapter2/Exercise2b.java
 */

class Exercise2b {
    public static void main(String[] args) {
        String city = "Houston";

        System.out.println(city.length());         // 7
        System.out.println(city.charAt(0));         // H
        System.out.println(city.charAt(3));         // s
        System.out.println(city.substring(3));      // ston
        System.out.println(city.substring(0, 4));   // Hous
        System.out.println(city.toUpperCase());     // HOUSTON
        System.out.println(city.toLowerCase());     // houston

        String city2 = "houston";
        System.out.println(city.equals(city2));     // false - cases differ

        /*
         * Indexes start at 0:
         * "Houston" -> H=0, o=1, u=2, s=3, t=4, o=5, n=6
         *
         * Now try the exercises below!
         */

        // Create a String called 'state' with your state name

        // Print the length of your state name

        // Print the first character of your state name using charAt

        // Print the last character using charAt and length() together
        // Hint: the last index is length() - 1

        // Print the first 3 characters using substring

        // Create two String variables with the same city name but different cases
        // Use equals() to compare them and print the result

        // Create a String called 'weatherReport' with a sentence about the weather
        // Print it in all uppercase
        // Print just the first word using substring
    }
}
