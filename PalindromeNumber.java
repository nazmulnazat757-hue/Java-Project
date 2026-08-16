import java.util.Scanner;

class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: - PalindromeNumber.java:7");
        int n = sc.nextInt();
        int temp = n, rev = 0;

        while (n > 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }

        if (temp == rev)
            System.out.println("Palindrome Number - PalindromeNumber.java:18");
        else
            System.out.println("Not a Palindrome Number - PalindromeNumber.java:20");
    }
}