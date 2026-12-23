package datastructures.stack;

/**
 * Manual test for {@link Stack}.
 *
 * <p>Purpose: push 6 elements, which forces the array to resize several times
 * (1 -> 2 -> 4 -> 8), then pop them one by one and print size and top at each step to
 * check the LIFO order (6, 5, 4, ...).
 *
 * <p>Expected: the last {@code peek()} runs on an empty stack and throws
 * {@link IllegalStateException}. This shows the empty-stack guard working.
 */
public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.push(6);

        System.out.println(stack.size());
        System.out.println(stack.peek());
        stack.pop();
        System.out.println(stack.size());
        System.out.println(stack.peek());
        stack.pop();
        System.out.println(stack.size());
        System.out.println(stack.peek());
        stack.pop();
        System.out.println(stack.size());
        System.out.println(stack.peek());
        stack.pop();
        System.out.println(stack.size());
        System.out.println(stack.peek());
        stack.pop();
        System.out.println(stack.size());
        System.out.println(stack.peek());
        stack.pop();
        System.out.println(stack.size());
        System.out.println(stack.peek());

    }
}
