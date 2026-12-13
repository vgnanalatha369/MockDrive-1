import java.util.Scanner;

public class SumOfDigitsUntilSingleDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = Math.abs(sc.nextInt());

        while (number >= 10) {
            int sum = 0;

            while (number > 0) {
                sum = sum + number % 10;
                number = number / 10;
            }

            number = sum;
        }

        System.out.println("Single digit sum: " + number);
        sc.close();
    }
}
