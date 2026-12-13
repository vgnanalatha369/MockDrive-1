import java.util.Scanner;
import java.util.Stack;

public class BalancedParentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an expression: ");
        String expression = sc.nextLine();

        Stack<Character> stack = new Stack<>();
        boolean balanced = true;

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    balanced = false;
                    break;
                }

                char opening = stack.pop();

                if ((ch == ')' && opening != '(') ||
                    (ch == '}' && opening != '{') ||
                    (ch == ']' && opening != '[')) {
                    balanced = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            balanced = false;
        }

        System.out.println(balanced ? "Balanced" : "Not Balanced");
        sc.close();
    }
}
