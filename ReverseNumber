import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int reverse = 0;

        while(n != 0) {
            int digit = n % 10;        // last digit nikalo
            reverse = reverse * 10 + digit; // reverse me add karo
            n = n / 10;               // last digit hata do
        }

        System.out.println("Reversed number: " + reverse);
    }
}