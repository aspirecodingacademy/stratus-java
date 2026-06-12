/*
 * Let's learn about Strings!
 */

class Exercise2a {
    public static void main(String[] args) {
        String city = "Houston";
        String condition = "sunny";

        System.out.println(city);
        System.out.println(condition);

        String forecast = city + " is " + condition + " today.";
        System.out.println(forecast);

        int temperature = 85;
        System.out.println("The temperature in " + city + " is " + temperature + " degrees.");

        // Create a String variable called 'state'
        String state = "Texas";
        System.out.println(state);

        // Create firstName and lastName, concatenate into fullName
        String firstName = "Jason";
        String lastName = "Hwang";
        String fullName = firstName + " " + lastName;
        System.out.println(fullName);

        // Create highTemp and weatherSummary
        int highTemp = 90;
        String weatherSummary = city + ", " + state + " will reach " + highTemp + " degrees today.";
        System.out.println(weatherSummary);

        // Create a String called 'season'
        String season = "summer";
        System.out.println("It is " + season + " and the weather is hot!");
    }
}
