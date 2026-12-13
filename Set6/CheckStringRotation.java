package Set6;

import java.util.Scanner;

public class CheckStringRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str1 = sc.nextLine();
        String str2 = sc.nextLine();

        boolean found = false;

        if (str1.length() == str2.length()) {
            String combined = str1 + str1;

            for (int i = 0; i <= combined.length() - str2.length(); i++) {
                int j = 0;

                while (j < str2.length()
                        && combined.charAt(i + j) == str2.charAt(j)) {
                    j++;
                }

                if (j == str2.length()) {
                    found = true;
                    break;
                }
            }
        }

        if (found) {
            System.out.println("Rotation");
        } else {
            System.out.println("Not Rotation");
        }

        sc.close();
    }
}