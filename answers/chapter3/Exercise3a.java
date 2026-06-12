/*
 * Let's learn how to create and use methods!
 */

class Exercise3a {
    static void showWeather() {
        System.out.println("Today's weather is beautiful!");
    }

    static void showTemperature() {
        System.out.println("The temperature is 75 degrees today.");
    }

    static void showForecast() {
        System.out.println("Tomorrow will be partly cloudy with a high of 78 degrees.");
    }

    static void showSeason() {
        System.out.println("It's fall - expect mild temperatures and changing leaves.");
    }

    public static void main(String[] args) {
        showWeather();
        showWeather();

        showTemperature();
        showForecast();
        showSeason();
    }
}
