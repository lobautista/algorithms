package datastructures.stack;

/**
 * Generic stack (LIFO: last in, first out) backed by a resizable array.
 *
 * <p>Purpose: build a stack from scratch to understand its constraints. You can only add
 * (push), remove (pop) or read (peek) the element on top. {@code top} is the index of the
 * top element (-1 means empty). When the array fills up, it doubles in size, the same way
 * {@code ArrayList} grows, so push is O(1) amortized.
 *
 * <ul>
 *   <li>push / pop / peek: O(1) (push is amortized because of resizing)</li>
 *   <li>Space: O(N)</li>
 * </ul>
 *
 * @param <T> the type of element the stack holds
 */
public class Stack<T> {
    // Java does not allow generic arrays (new T[]), so the stack uses Object[] and casts on read.
    private Object [] elements;
    // Index of the top element; -1 when the stack is empty.
    private int top = -1;

    public Stack () {
        // Starts with capacity 1 on purpose so that the resizing logic is exercised quickly.
        this.elements = new Object[1];
    }

    /** Adds an element on top, growing the array first if it is full. */
    public void push(T o) {
        if (isFull()) {
            increaseStack();
        }
        this.elements[++ this.top] = o;
    }

    /** Removes and returns the top element. Throws if the stack is empty. */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        T element = (T) this.elements[top];
        // Clear the slot so that the removed object can be garbage-collected.
        this.elements[this.top] = null;
        top--;
        return element;
    }

    /** Returns the top element without removing it. Throws if the stack is empty. */
    public T peek () {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return (T) this.elements[top];
    }

    private boolean isFull() {
        return top == this.elements.length - 1;
    }

    /** Doubles the capacity by copying the elements into a new array twice as big. */
    private void increaseStack() {
        Object [] newElements = new Object[this.elements.length * 2];
        for (int i = 0; i < this.elements.length; i ++) {
            newElements[i] = this.elements[i];
        }
        this.elements = newElements;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }
}
