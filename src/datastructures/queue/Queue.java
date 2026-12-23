package datastructures.queue;

/**
 * Generic queue (FIFO: first in, first out) backed by a resizable array.
 *
 * <p>Purpose: build a queue from scratch. Elements are added at the back (enqueue) and
 * removed from the front (dequeue), so the first element added is the first one out.
 * {@code top} is the index of the last element (the back of the queue).
 *
 * <p>This first version keeps the front at index 0, so every dequeue shifts all remaining
 * elements one step left, which costs O(N). {@link Queue2} is meant to fix this with a
 * circular buffer (front/rear pointers) that makes dequeue O(1).
 *
 * <ul>
 *   <li>enqueue: O(1) amortized (the array doubles when full)</li>
 *   <li>dequeue: O(N) because of the shift</li>
 *   <li>read (front element): O(1)</li>
 * </ul>
 *
 * <p>Note: dequeue and read do not check for an empty queue.
 *
 * @param <T> the type of element the queue holds
 */
public class Queue <T>{
    private Object [] elements;
    // Index of the last element (back of the queue); -1 when empty.
    private int top = -1;

    public Queue () {
        this.elements = new Object[8];
    }

    /** Adds an element at the back, growing the array first if it is full. */
    public void enqueue (T o) {
        if (isFull()) {
            increaseQueue();
        }
        this.elements[++top] = o;
    }

    /** Removes and returns the front element, then shifts the rest left. */
    public T dequeue () {
        T element = (T) this.elements[0];
        shiftElements();
        this.top --;
        return element;
    }

    /** Moves every element one position left to fill the gap at index 0. */
    private void shiftElements() {
        for (int i = 0; i < this.top; i ++) {
            this.elements[i] = this.elements[i + 1];
        }
        // Clear the now duplicated last slot.
        this.elements[this.top] = null;
    }

    /** Returns the front element without removing it. */
    public T read () {
        return (T) this.elements[0];
    }

    private boolean isFull() {
        return this.top == this.elements.length - 1;
    }

    /** Doubles the capacity by copying the elements into a new array twice as big. */
    private void increaseQueue() {
        Object [] newElements = new Object[this.elements.length * 2];
        for (int i = 0; i < this.elements.length; i ++) {
            newElements[i] = this.elements[i];
        }
        this.elements = newElements;
    }
}
