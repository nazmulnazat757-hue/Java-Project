import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: - DecimalToBinary.java:7");
        int n = sc.nextInt();

        String binary = Integer.toBinaryString(n);

        System.out.println("Binary = - DecimalToBinary.java:12" + binary);
    }
}