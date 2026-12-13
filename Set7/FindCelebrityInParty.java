package Set7;

import java.util.Scanner;

public class FindCelebrityInParty {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int candidate = 0;

        for (int i = 1; i < n; i++) {
            if (arr[candidate][i] == 1) {
                candidate = i;
            }
        }

        boolean celebrity = true;

        for (int i = 0; i < n; i++) {
            if (i != candidate) {
                if (arr[candidate][i] == 1 || arr[i][candidate] == 0) {
                    celebrity = false;
                    break;
                }
            }
        }

        if (celebrity) {
            System.out.println("Celebrity = " + candidate);
        } else {
            System.out.println("No Celebrity");
        }

        sc.close();
    }
}