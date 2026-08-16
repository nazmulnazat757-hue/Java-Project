import java.util.Scanner;

public class Series {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: - Series.java:7");
        int n = sc.nextInt();

        double sum = 0;

        for (int i = 1; i <= n; i++) {
            sum = sum + (double) i / ((i + 1) * (i + 1));
        }

        System.out.println("Sum = - Series.java:16" + sum);
    }
}