import java.util.Scanner;
import java.util.Arrays;
public class MinimumCoins {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of coin denominations: ");
        int n = sc.nextInt();
        int[] coins = new int[n];
        System.out.println("Enter coin denominations:");
        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
            if (coins[i] <= 0) {
                System.out.println("Coin denominations must be positive");
                sc.close(); return;
            }
        }
        System.out.print("Enter amount: ");
        int amount = sc.nextInt();
        if (amount < 0) {
            System.out.println("Amount cannot be negative");
            sc.close(); return;
        }
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (int current = 1; current <= amount; current++)
            for (int coin : coins)
                if (coin <= current)
                    dp[current] = Math.min(dp[current], dp[current - coin] + 1);
        System.out.println("Minimum coins: " + (dp[amount] > amount ? -1 : dp[amount]));
        sc.close();
    }
}
