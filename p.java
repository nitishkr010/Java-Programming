import java.util.Scanner;
public class p {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the temperature value: ");
        double temperature = scanner.nextDouble();

        System.out.print("Enter the unit of measurement (Celsius or Fahrenheit): ");
        String unit = scanner.next().toLowerCase();

        if (unit.equals("celsius")) {
            double convertedTemperature = celsiusToFahrenheit(temperature);
            System.out.println(temperature + " Celsius is " + convertedTemperature + " Fahrenheit.");
        } else if (unit.equals("fahrenheit")) {
            double convertedTemperature = fahrenheitToCelsius(temperature);
            System.out.println(temperature + " Fahrenheit is " + convertedTemperature + " Celsius.");
        } else {
            System.out.println("Invalid unit. Please enter either Celsius or Fahrenheit.");
        }

        scanner.close();
    }

    private static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9/5) + 32;
    }

    private static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }
}
    

