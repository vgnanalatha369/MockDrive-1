import java.util.Scanner;

public class CountEvenAndOddDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        long number = Math.abs(sc.nextLong());

        int evenCount = 0;
        int oddCount = 0;

        if (number == 0) {
            evenCount = 1;
        } else {
            while (number > 0) {
                int digit = (int) (number % 10);

                if (digit % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }

                number /= 10;
            }
        }

        System.out.println("Even Digits: " + evenCount);
        System.out.println("Odd Digits: " + oddCount);
        sc.close();
    }
}
