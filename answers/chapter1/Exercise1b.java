/*
 * Let's learn about arithmetic with variables!
 */

class Exercise1b {
    public static void main(String[] args) {
        int monday = 75;
        int tuesday = 78;
        int wednesday = 72;

        int total = monday + tuesday + wednesday;
        System.out.println("Total: " + total);

        int avgInt = total / 3;
        System.out.println("Average (int): " + avgInt);

        double avgDouble = (double) total / 3;
        System.out.println("Average (double): " + avgDouble);

        // Five days of high temperatures
        int day1 = 75;
        int day2 = 78;
        int day3 = 72;
        int day4 = 80;
        int day5 = 76;

        int sum = day1 + day2 + day3 + day4 + day5;
        System.out.println("Sum: " + sum);

        double average = (double) sum / 5;
        System.out.println("Average: " + average);

        int highest = 80;
        int lowest = 72;
        int difference = highest - lowest;
        System.out.println("Temperature difference: " + difference);

        // int division drops the decimal; double division keeps it
        int intResult = 100 / 3;
        double doubleResult = (double) 100 / 3;
        System.out.println("100 / 3 as int: " + intResult);
        System.out.println("100 / 3 as double: " + doubleResult);

        int remainder = 17 % 5;
        System.out.println("17 % 5 = " + remainder);
    }
}
