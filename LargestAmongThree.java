import java.util.Scanner;

public class LargestAmongThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three numbers: - LargestAmongThree.java:7");

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a >= b && a >= c) {
            System.out.println("Largest = - LargestAmongThree.java:14" + a);
        } else if (b >= a && b >= c) {
            System.out.println("Largest = - LargestAmongThree.java:16" + b);
        } else {
            System.out.println("Largest = - LargestAmongThree.java:18" + c);
        }
    }
}