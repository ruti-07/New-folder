import java.util.Scanner;

public class Temperature {
    double celsius, fahrenheit;

    void convertToFahrenheit() {
        fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Temperature obj = new Temperature();
        System.out.print("Enter temperature in Celsius: ");
        obj.celsius = scanner.nextDouble();
        obj.convertToFahrenheit();
                scanner.close();
    }
}
