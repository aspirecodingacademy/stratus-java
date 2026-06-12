/*
 * Let's learn about methods that return values!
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

    static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    static int maxTemp(int a, int b) {
        if (a > b) return a;
        return b;
    }

    static String formatWeather(String city, int temp) {
        return city + ": " + temp + "°F";
    }

    public static void main(String[] args) {
        double avg = average(75, 82, 79);
        System.out.println("Average temperature: " + avg);

        String description = describeTemp(92);
        System.out.println("It is " + description + " today.");

        System.out.println("Average: " + average(68, 71, 74));

        System.out.println(celsiusToFahrenheit(0));
        System.out.println(celsiusToFahrenheit(20));
        System.out.println(celsiusToFahrenheit(37));
        System.out.println(celsiusToFahrenheit(100));

        System.out.println(maxTemp(85, 92));
        System.out.println(maxTemp(70, 65));

        System.out.println(formatWeather("Houston", 90));
        System.out.println(formatWeather("Seattle", 65));
        System.out.println(formatWeather("Denver", 75));
    }
}
