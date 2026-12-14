import java.util.Scanner;
public class ReverseNumberLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = input.nextInt();
        int sign = (num < 0) ? -1 : 1, n = Math.abs(num), rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        System.out.println("Reversed number: " + (sign * rev));
        input.close();
    }
}
