/*
 * Let's learn about boolean expressions and logical operators!
 */

class Exercise4c {
    public static void main(String[] args) {
        int temperature = 88;
        boolean isHumid = true;
        boolean isRaining = false;
        boolean isSunny = true;

        if (temperature > 80 && isHumid) {
            System.out.println("Hot and humid - feels like a sauna!");
        }

        if (isRaining || temperature < 50) {
            System.out.println("You might want to stay inside.");
        } else {
            System.out.println("Great day to be outside!");
        }

        if (!isRaining) {
            System.out.println("No rain today.");
        }

        if (isSunny && !isRaining && temperature > 70) {
            System.out.println("Perfect day for outdoor activities!");
        }

        // Beach day check
        boolean isWindy = false;
        if (temperature >= 80 && isSunny && !isWindy) {
            System.out.println("Beach day!");
        } else {
            System.out.println("Not a beach day.");
        }

        // Storm warning
        int windSpeed = 45;
        if (temperature < 32 || windSpeed > 50) {
            System.out.println("Storm warning!");
        } else {
            System.out.println("No storm warning.");
        }

        // Weather advisory for extreme conditions
        if (temperature > 100 || temperature < 20 || windSpeed > 60) {
            System.out.println("Weather advisory.");
        }

        // UV protection
        boolean isCloudy = false;
        if (!isCloudy) {
            System.out.println("UV protection needed.");
        }
    }
}
