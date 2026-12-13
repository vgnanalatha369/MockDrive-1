import java.util.Scanner;
public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int number = sc.nextInt();
        if (number == 0) {
            System.out.println("Binary: 0");
        } else if (number < 0) {
            System.out.println("Please enter a non-negative number");
        } else {
            String binary = "";
            while (number > 0) {
                binary = (number % 2) + binary;
                number /= 2;
            }
            System.out.println("Binary: " + binary);
        }
        sc.close();
    }
}
