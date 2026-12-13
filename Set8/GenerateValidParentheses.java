package Set8;

import java.util.Scanner;

public class GenerateValidParentheses {

    static void generate(String result, int open, int close, int n) {

        if (result.length() == 2 * n) {
            System.out.print(result + " ");
            return;
        }

        if (open < n) {
            generate(result + "(", open + 1, close, n);
        }

        if (close < open) {
            generate(result + ")", open, close + 1, n);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        generate("", 0, 0, n);

        sc.close();
    }
}