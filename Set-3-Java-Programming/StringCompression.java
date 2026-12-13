import java.util.Scanner;

public class StringCompression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < str.length()) {
            char current = str.charAt(i);
            int count = 0;

            while (i < str.length() && str.charAt(i) == current) {
                count++;
                i++;
            }

            result.append(current).append(count);
        }

        System.out.println("Compressed string: " + result);
        sc.close();
    }
}
