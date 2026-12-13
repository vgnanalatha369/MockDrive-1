import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class GroupAnagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of words: ");
        int n = sc.nextInt();
        Map<String, List<String>> groups = new HashMap<>();
        System.out.println("Enter words:");
        for (int i = 0; i < n; i++) {
            String word = sc.next();
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            groups.putIfAbsent(key, new ArrayList<>());
            groups.get(key).add(word);
        }
        System.out.println("Grouped anagrams: " + groups.values());
        sc.close();
    }
}
