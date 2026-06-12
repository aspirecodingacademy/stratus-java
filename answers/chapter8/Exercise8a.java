/*
 * Let's learn about classes and objects!
 */

class WeatherStation {
    String city;
    int temperature;
    boolean isRaining;

    WeatherStation(String city, int temperature, boolean isRaining) {
        this.city = city;
        this.temperature = temperature;
        this.isRaining = isRaining;
    }

    void printStatus() {
        System.out.println(city + ": " + temperature + " degrees");
        if (isRaining) {
            System.out.println("  Rain is falling in " + city);
        }
    }

    String getCondition() {
        if (temperature >= 90) return "hot";
        if (temperature >= 70) return "warm";
        return "cool";
    }

    String getRainMessage() {
        if (isRaining) return "Bring an umbrella!";
        return "No rain today.";
    }

    boolean isComfortable() {
        return temperature >= 65 && temperature <= 85 && !isRaining;
    }
}

class Exercise8a {
    public static void main(String[] args) {
        WeatherStation houston = new WeatherStation("Houston", 88, false);
        WeatherStation seattle = new WeatherStation("Seattle", 62, true);

        houston.printStatus();
        seattle.printStatus();

        System.out.println(houston.city + " is " + houston.getCondition());
        System.out.println(seattle.city + " is " + seattle.getCondition());

        houston.temperature = 95;
        System.out.println("Updated: " + houston.city + " is now " + houston.temperature);

        // Third station
        WeatherStation denver = new WeatherStation("Denver", 75, false);
        denver.printStatus();

        // Rain messages
        System.out.println(houston.getRainMessage());
        System.out.println(seattle.getRainMessage());
        System.out.println(denver.getRainMessage());

        // isComfortable
        System.out.println("Houston comfortable? " + houston.isComfortable());
        System.out.println("Seattle comfortable? " + seattle.isComfortable());
        System.out.println("Denver comfortable? " + denver.isComfortable());

        // Array of stations
        WeatherStation[] stations = {houston, seattle, denver};
        for (int i = 0; i < stations.length; i++) {
            stations[i].printStatus();
        }
    }
}
