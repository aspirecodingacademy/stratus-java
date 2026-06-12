/*
 * Let's learn about conditionals!
 */

class Exercise4a {
    public static void main(String[] args) {
        int temperature = 85;

        if (temperature > 80) {
            System.out.println("It's hot today! Stay hydrated.");
        } else {
            System.out.println("The temperature is comfortable.");
        }

        boolean isRaining = false;

        if (isRaining) {
            System.out.println("Bring an umbrella!");
        } else {
            System.out.println("No umbrella needed today.");
        }

        // Humidity check
        int humidity = 75;
        if (humidity > 70) {
            System.out.println("It feels muggy outside.");
        } else {
            System.out.println("The air feels comfortable.");
        }

        // Wind speed check
        int windSpeed = 25;
        if (windSpeed > 30) {
            System.out.println("It's very windy - hold onto your hat!");
        } else {
            System.out.println("Winds are calm today.");
        }

        // Sunny check
        boolean isSunny = true;
        if (isSunny) {
            System.out.println("Wear sunscreen - it's bright out there!");
        } else {
            System.out.println("Cloudy skies today, no sunscreen needed.");
        }
    }
}
