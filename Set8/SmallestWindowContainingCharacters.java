package Set8;

import java.util.Scanner;

public class SmallestWindowContainingCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        String target = sc.nextLine();

        if (target.length() == 0) {
            System.out.println("");
            sc.close();
            return;
        }

        int[] frequency = new int[65536];

        for (int i = 0; i < target.length(); i++) {
            frequency[target.charAt(i)]++;
        }

        int left = 0;
        int required = target.length();

        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            if (frequency[ch] > 0) {
                required--;
            }

            frequency[ch]--;

            while (required == 0) {

                int length = right - left + 1;

                if (length < minLength) {
                    minLength = length;
                    start = left;
                }

                char leftChar = str.charAt(left);
                frequency[leftChar]++;

                if (frequency[leftChar] > 0) {
                    required++;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println("No Window");
        } else {
            System.out.println(str.substring(start, start + minLength));
        }

        sc.close();
    }
}