package level2;

import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double temperature = 0;
        int choice = 0;

        System.out.println("===== TEMPERATURE CONVERTER =====");
        System.out.print("Enter the temperature value: ");
        temperature = input.nextDouble();

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Choose the conversion direction (1 or 2): ");
        choice = input.nextInt();

        if (choice == 1) {
            double result = round(celsiusToFahrenheit(temperature));
            System.out.println(temperature + " C = " + result + " F");
        } else if (choice == 2) {
            double result = round(fahrenheitToCelsius(temperature));
            System.out.println(temperature + " F = " + result + " C");
        } else {
            System.out.println("Invalid choice. Please select 1 or 2.");
        }

        System.out.println();
        System.out.println("Common reference points:");
        System.out.println("0 C = " + celsiusToFahrenheit(0) + " F");
        System.out.println("100 C = " + celsiusToFahrenheit(100) + " F");
        System.out.println("32 F = " + fahrenheitToCelsius(32) + " C");
        System.out.println("212 F = " + fahrenheitToCelsius(212) + " C");

        input.close();
    }

    static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    static double round(double value) {
        return Math.round(value * 100) / 100.0;
    }
}
