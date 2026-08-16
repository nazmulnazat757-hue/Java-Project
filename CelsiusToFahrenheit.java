import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Celsius: - CelsiusToFahrenheit.java:7");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Fahrenheit = - CelsiusToFahrenheit.java:12" + fahrenheit);
    }
}