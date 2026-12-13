package Set8;

import java.util.Scanner;

public class CoinChangeCombinations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] coins = new int[n];

        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
        }

        int amount = sc.nextInt();

        long[] dp = new long[amount + 1];

        dp[0] = 1;

        for (int i = 0; i < n; i++) {

            for (int j = coins[i]; j <= amount; j++) {

                dp[j] += dp[j - coins[i]];
            }
        }

        System.out.println(dp[amount]);

        sc.close();
    }
}