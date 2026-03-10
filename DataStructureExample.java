import java.util.Stack;

public class DataStructureExample {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        // Push elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack after push operations: " + stack);

        // Pop element
        int removed = stack.pop();
        System.out.println("Removed element: " + removed);

        // Peek element
        System.out.println("Top element: " + stack.peek());

        // Display stack
        System.out.println("Final Stack: " + stack);
    }
}


Output :
Stack after push operations: [10, 20, 30]
Removed element: 30
Top element: 20
Final Stack: [10, 20]
