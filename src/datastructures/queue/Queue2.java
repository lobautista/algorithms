package datastructures.queue;

import java.util.Arrays;

/**
 * Circular queue (work in progress).
 *
 * <p>Goal: an improved version of {@link Queue} that uses a circular buffer. Instead of
 * shifting elements on every dequeue, it moves the {@code front} and {@code rear} indexes
 * forward and wraps them around with modulo ({@code (index + 1) % capacity}). This makes
 * enqueue and dequeue O(1).
 *
 * <p>Current state: only the fields and constructor exist. {@code main} is a warm-up for the
 * wrap-around idea: it rotates an array one position right by moving each element to
 * {@code (i + 1) % length}, so the last element wraps to index 0.
 * Expected output: [5, 1, 2, 3, 4]
 */
public class Queue2 {
    private Object [] elements;
    // Index of the first element (the next one to dequeue).
    private int front;
    // Index where the next element will be enqueued.
    private int rear;
    // Number of elements stored. Needed because front == rear can mean either empty or full.
    private int size;

    public Queue2() {
        this.elements = new Object[8];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }

    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 4, 5};
        int [] rotatedArr = new int [arr.length];
        for (int i = 0; i < arr.length; i ++) {
            // Modulo wraps the last index back to 0, the same trick a circular queue uses.
            int newPosition = (i + 1) % arr.length;
            rotatedArr[newPosition] = arr[i];

        }

        System.out.println(Arrays.toString(rotatedArr));
    }
}
