/*
 * Let's learn about else if chains!
 */

class Exercise4b {
    public static void main(String[] args) {
        int temperature = 78;

        if (temperature >= 90) {
            System.out.println("Extreme heat warning!");
        } else if (temperature >= 80) {
            System.out.println("Hot day - great for the beach.");
        } else if (temperature >= 65) {
            System.out.println("Perfect weather for a walk.");
        } else if (temperature >= 50) {
            System.out.println("A bit chilly - grab a light jacket.");
        } else {
            System.out.println("Cold day - bundle up!");
        }

        // Humidity classification
        int humidity = 55;
        if (humidity <= 30) {
            System.out.println("Low humidity - great air quality.");
        } else if (humidity <= 60) {
            System.out.println("Comfortable humidity.");
        } else if (humidity <= 80) {
            System.out.println("Moderately humid.");
        } else {
            System.out.println("Very humid - feels muggy.");
        }

        // Wind speed classification
        int windSpeed = 22;
        if (windSpeed <= 5) {
            System.out.println("Calm.");
        } else if (windSpeed <= 15) {
            System.out.println("Light breeze.");
        } else if (windSpeed <= 30) {
            System.out.println("Moderate wind.");
        } else if (windSpeed <= 50) {
            System.out.println("Strong wind - use caution.");
        } else {
            System.out.println("Dangerous winds!");
        }

        // UV index classification
        int uvIndex = 7;
        if (uvIndex <= 2) {
            System.out.println("Low UV - no protection needed.");
        } else if (uvIndex <= 5) {
            System.out.println("Moderate UV - wear sunscreen.");
        } else if (uvIndex <= 7) {
            System.out.println("High UV - seek shade midday.");
        } else {
            System.out.println("Very high UV - stay inside!");
        }
    }
}
