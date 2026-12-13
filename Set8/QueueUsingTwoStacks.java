package Set8;

import java.util.Scanner;
import java.util.Stack;

public class QueueUsingTwoStacks {

    static Stack<Integer> stack1 = new Stack<>();
    static Stack<Integer> stack2 = new Stack<>();

    static void enqueue(int value) {
        stack1.push(value);
    }

    static int dequeue() {
        if (stack1.isEmpty() && stack2.isEmpty()) {
            return -1;
        }

        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }

        return stack2.pop();
    }

    static int peek() {
        if (stack1.isEmpty() && stack2.isEmpty()) {
            return -1;
        }

        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }

        return stack2.peek();
    }

    static boolean isEmpty() {
        return stack1.isEmpty() && stack2.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        enqueue(10);
        enqueue(20);
        enqueue(30);

        System.out.println("Dequeued = " + dequeue());
        System.out.println("Front = " + peek());

        System.out.println("Is Empty = " + isEmpty());

        sc.close();
    }
}