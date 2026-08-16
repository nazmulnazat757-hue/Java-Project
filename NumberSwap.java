import java.util.Scanner;

public class NumberSwap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: - NumberSwap.java:7");
        int a = sc.nextInt();

        System.out.print("Enter second number: - NumberSwap.java:10");
        int b = sc.nextInt();

        System.out.println("Before swap: a = - NumberSwap.java:13" + a + ", b = " + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swap: a = - NumberSwap.java:19" + a + ", b = " + b);
    }
}