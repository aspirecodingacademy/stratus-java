/*
 * Let's learn about methods with parameters!
 */

class Exercise3b {
    static void showCityWeather(String city) {
        System.out.println("The weather in " + city + " is sunny today.");
    }

    static void showTemperature(String city, int temp) {
        System.out.println(city + " has a high of " + temp + " degrees.");
    }

    static void showForecast(String day, int temp) {
        System.out.println("On " + day + " the high will be " + temp + " degrees.");
    }

    static void showWeatherAlert(String city, boolean isStormy) {
        if (isStormy) {
            System.out.println("Storm warning for " + city + "! Stay indoors.");
        } else {
            System.out.println(city + " is all clear - enjoy the weather!");
        }
    }

    public static void main(String[] args) {
        showCityWeather("Houston");
        showCityWeather("Austin");
        showCityWeather("Dallas");

        showTemperature("Houston", 90);
        showTemperature("Seattle", 65);

        showForecast("Monday", 85);
        showForecast("Tuesday", 80);
        showForecast("Wednesday", 72);

        showWeatherAlert("Houston", true);
        showWeatherAlert("Austin", false);
    }
}
