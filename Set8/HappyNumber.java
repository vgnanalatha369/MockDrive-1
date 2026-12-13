package Set8;

import java.util.Scanner;
import java.util.HashSet;

public class HappyNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();

        while (n != 1 && !set.contains(n)) {
            set.add(n);

            int sum = 0;

            while (n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n /= 10;
            }

            n = sum;
        }

        if (n == 1) {
            System.out.println("Happy Number");
        } else {
            System.out.println("Not Happy Number");
        }

        sc.close();
    }
}