import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: - EvenOdd.java:7");
        int n = sc.nextInt();

        if (n % 2 == 0) {
            System.out.println("Even Number - EvenOdd.java:11");
        } else {
            System.out.println("Odd Number - EvenOdd.java:13");
        }
    }
}