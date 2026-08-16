import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: - SimpleCalculator.java:7");
        double a = sc.nextDouble();

        System.out.print("Enter operator (+, , *, /): - SimpleCalculator.java:10");
        char operator = sc.next().charAt(0);

        System.out.print("Enter second number: - SimpleCalculator.java:13");
        double b = sc.nextDouble();

        switch (operator) {

            case '+':
                System.out.println("Result = - SimpleCalculator.java:19" + (a + b));
                break;

            case '-':
                System.out.println("Result = - SimpleCalculator.java:23" + (a - b));
                break;

            case '*':
                System.out.println("Result = - SimpleCalculator.java:27" + (a * b));
                break;

            case '/':
                if (b != 0) {
                    System.out.println("Result = - SimpleCalculator.java:32" + (a / b));
                } else {
                    System.out.println("Cannot divide by zero. - SimpleCalculator.java:34");
                }
                break;

            default:
                System.out.println("Invalid operator. - SimpleCalculator.java:39");
        }
    }
}