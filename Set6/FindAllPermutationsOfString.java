package Set6;

import java.util.Scanner;

public class FindAllPermutationsOfString {

    static void permutation(String str, String result) {

        if (str.length() == 0) {
            System.out.print(result + " ");
            return;
        }

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            String remaining = str.substring(0, i)
                    + str.substring(i + 1);

            permutation(remaining, result + ch);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        permutation(str, "");

        sc.close();
    }
}