import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;
public class WordBreakProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        System.out.print("Enter number of dictionary words: ");
        int n = Integer.parseInt(sc.nextLine());
        Set<String> dictionary = new HashSet<>();
        System.out.println("Enter dictionary words:");
        for (int i = 0; i < n; i++) dictionary.add(sc.nextLine());
        boolean[] dp = new boolean[str.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= str.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dictionary.contains(str.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        System.out.println("Can be segmented: " + dp[str.length()]);
        sc.close();
    }
}
