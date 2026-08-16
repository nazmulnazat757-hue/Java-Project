import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: - GCD.java:8");
        int a = sc.nextInt();

        System.out.print("Enter second number: - GCD.java:11");
        int b = sc.nextInt();

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        System.out.println("GCD = - GCD.java:20" + a);
    }
}