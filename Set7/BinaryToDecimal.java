package Set7;

import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String binary = sc.nextLine();

        int decimal = 0;
        int power = 1;

        for (int i = binary.length() - 1; i >= 0; i--) {
            int digit = binary.charAt(i) - '0';

            decimal += digit * power;
            power *= 2;
        }

        System.out.println(decimal);

        sc.close();
    }
}