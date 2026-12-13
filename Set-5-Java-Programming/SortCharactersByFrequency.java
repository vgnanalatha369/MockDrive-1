import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class SortCharactersByFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        Map<Character, Integer> frequency = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }

        List<Character> characters = new ArrayList<>(frequency.keySet());

        Collections.sort(characters, (a, b) -> {
            int compareFrequency = frequency.get(b) - frequency.get(a);

            if (compareFrequency != 0) {
                return compareFrequency;
            }

            return Character.compare(a, b);
        });

        StringBuilder result = new StringBuilder();

        for (char ch : characters) {
            for (int i = 0; i < frequency.get(ch); i++) {
                result.append(ch);
            }
        }

        System.out.println("Sorted string: " + result);
        sc.close();
    }
}
