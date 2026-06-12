/*
 * Let's learn about String methods!
 */

class Exercise2b {
    public static void main(String[] args) {
        String city = "Houston";

        System.out.println(city.length());
        System.out.println(city.charAt(0));
        System.out.println(city.charAt(3));
        System.out.println(city.substring(3));
        System.out.println(city.substring(0, 4));
        System.out.println(city.toUpperCase());
        System.out.println(city.toLowerCase());

        String city2 = "houston";
        System.out.println(city.equals(city2));

        // State name exercises
        String state = "Texas";
        System.out.println(state.length());
        System.out.println(state.charAt(0));

        // Last character using length() - 1
        System.out.println(state.charAt(state.length() - 1));

        // First 3 characters
        System.out.println(state.substring(0, 3));

        // Compare two strings with different cases
        String state1 = "Texas";
        String state2 = "TEXAS";
        System.out.println(state1.equals(state2));

        // Weather report exercises
        String weatherReport = "Today is sunny and warm in Houston.";
        System.out.println(weatherReport.toUpperCase());

        // Print just "Today" using substring up to the first space (index 5)
        System.out.println(weatherReport.substring(0, 5));
    }
}
