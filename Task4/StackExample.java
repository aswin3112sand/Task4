import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        // Push elements
        System.out.println("Pushing elements into stack...");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Current Stack: " + stack);

        // Pop an element
        System.out.println("\nPopping element: " + stack.pop());
        System.out.println("Stack after pop: " + stack);

        // Peek top element
        System.out.println("\nTop element (peek): " + stack.peek());
        System.out.println("Final Stack: " + stack);
    }
}
