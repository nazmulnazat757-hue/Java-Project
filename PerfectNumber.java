import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: - PerfectNumber.java:7");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum = sum + i;
            }
        }

        if (sum == n) {
            System.out.println("Perfect Number - PerfectNumber.java:19");
        } else {
            System.out.println("Not a Perfect Number - PerfectNumber.java:21");
        }
    }
}