/*
 * Let's go deeper into classes - encapsulation and design!
 */

import java.util.ArrayList;

class Forecast {
    private String city;
    private int highTemp;
    private int lowTemp;
    private String condition;

    Forecast(String city, int highTemp, int lowTemp, String condition) {
        this.city = city;
        this.highTemp = highTemp;
        this.lowTemp = lowTemp;
        this.condition = condition;
    }

    public String getCity() { return city; }
    public int getHighTemp() { return highTemp; }
    public int getLowTemp() { return lowTemp; }
    public String getCondition() { return condition; }

    public void setHighTemp(int temp) {
        if (temp >= -50 && temp <= 150) {
            highTemp = temp;
        }
    }

    public int getRange() {
        return highTemp - lowTemp;
    }

    public String getSummary() {
        return city + ": High " + highTemp + ", Low " + lowTemp + ", " + condition;
    }

    public boolean isFreezing() {
        return lowTemp < 32;
    }

    public String toUpperCity() {
        return city.toUpperCase();
    }
}

class Exercise8b {
    public static void main(String[] args) {
        Forecast f1 = new Forecast("Houston", 92, 74, "sunny");
        Forecast f2 = new Forecast("Denver", 68, 45, "cloudy");

        System.out.println(f1.getSummary());
        System.out.println(f2.getSummary());

        System.out.println("Houston range: " + f1.getRange() + " degrees");

        System.out.println("City: " + f1.getCity());
        System.out.println("High: " + f1.getHighTemp());

        f1.setHighTemp(95);
        System.out.println("Updated: " + f1.getSummary());

        // isFreezing
        Forecast minneapolis = new Forecast("Minneapolis", 20, 8, "snowy");
        System.out.println(minneapolis.getCity() + " is freezing? " + minneapolis.isFreezing());
        System.out.println(f1.getCity() + " is freezing? " + f1.isFreezing());

        // toUpperCity
        System.out.println(f1.toUpperCity());
        System.out.println(f2.toUpperCity());

        // Weekly forecast ArrayList
        ArrayList<Forecast> weeklyForecast = new ArrayList<Forecast>();
        weeklyForecast.add(new Forecast("Houston", 92, 74, "sunny"));
        weeklyForecast.add(new Forecast("Houston", 88, 71, "partly cloudy"));
        weeklyForecast.add(new Forecast("Houston", 95, 78, "hot"));
        weeklyForecast.add(new Forecast("Houston", 85, 68, "cloudy"));

        for (Forecast f : weeklyForecast) {
            System.out.println(f.getSummary());
        }

        // Find highest highTemp
        Forecast hottest = weeklyForecast.get(0);
        for (Forecast f : weeklyForecast) {
            if (f.getHighTemp() > hottest.getHighTemp()) {
                hottest = f;
            }
        }
        System.out.println("Hottest day: " + hottest.getSummary());
    }
}
