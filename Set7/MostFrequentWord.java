package Set7;

import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class MostFrequentWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String sentence = sc.nextLine();

        sentence = sentence.toLowerCase();
        sentence = sentence.replaceAll("[^a-z0-9\\s]", "");

        String[] words = sentence.trim().split("\\s+");

        HashMap<String, Integer> map = new HashMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }

        String answer = "";
        int max = 0;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String word = entry.getKey();
            int count = entry.getValue();

            if (count > max || (count == max &&
                    (answer.isEmpty() || word.compareTo(answer) < 0))) {
                max = count;
                answer = word;
            }
        }

        System.out.println(answer);

        sc.close();
    }
}