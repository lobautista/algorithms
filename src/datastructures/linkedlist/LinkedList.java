package datastructures.linkedlist;

import java.util.Objects;

/**
 * Generic singly linked list.
 *
 * <p>Purpose: build a node-based structure and compare it with arrays. Each {@link Node}
 * holds a value and a reference to the next node. The list keeps a {@code head} (first node)
 * and a {@code tail} (last node).
 *
 * <p>Trade-offs this exercise shows:
 * <ul>
 *   <li>Read / search by position: O(N), because you have to walk the list from the head
 *       (an array reads by index in O(1)).</li>
 *   <li>Insert at the beginning: O(1), because no elements need to shift (an array needs O(N)).</li>
 *   <li>Insert at the end: O(N) without a tail ({@link #addLast}),
 *       O(1) with a tail ({@link #addLastV2}).</li>
 * </ul>
 *
 * <p>Note: {@link #addLast} and {@link #insertAtIndex} do not update {@code tail}, so it is safest
 * not to mix them with {@link #addLastV2} on the same list.
 *
 * @param <T> the type of element the list holds
 */
public class LinkedList<T> {
    /** One element of the list: a value plus a link to the next node (null at the end). */
    static class Node<T> {
        private final T data;
        private Node<T> next;

        public Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;

    public LinkedList() {
        this.head = null;
        this.tail = null;
    }

    /** Inserts at the beginning in O(1): the new node points to the old head and becomes the head. */
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = this.head;
        this.head = newNode;
        // In an empty list, the first node is both the head and the tail.
        if (this.tail == null) {
            this.tail = newNode;
        }
    }

    /** Returns the value at {@code index} by walking from the head: O(N). */
    public T read(int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        Node<T> currentNode = this.head;
        // Follow "next" links index times, stopping early if the list ends.
        for (int i = 0; i < index && currentNode != null; i++) {
            currentNode = currentNode.next;
        }
        // The list ended before reaching the index.
        if (currentNode == null) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        return currentNode.data;
    }

    /** Linear search: returns the index of the first node equal to {@code value}, or -1. O(N). */
    public int indexOf(T value) {
        Node<T> currentNode = this.head;
        int currentIndex = 0;
        while (currentNode != null) {
            // Objects.equals is null-safe, so the list can search for null values.
            if (Objects.equals(value, currentNode.data)) {
                return currentIndex;
            }
            currentNode = currentNode.next;
            currentIndex++;
        }
        return -1;
    }

    /** Appends without using the tail: walks to the last node first, so O(N). */
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (this.head == null) {
            this.head = newNode;
            return;
        }
        Node<T> currentNode = this.head;
        while (currentNode.next != null) {
            currentNode = currentNode.next;
        }
        currentNode.next = newNode;
    }

    /** Appends using the tail: O(1), because there is no need to walk the list. */
    public void addLastV2(T data) {
        Node<T> newNode = new Node<>(data);
        if (this.head == null) {
            this.head = newNode;
        } else {
            this.tail.next = newNode;
        }
        this.tail = newNode;
    }

    /**
     * Inserts {@code data} so that it ends up at {@code index}.
     * Walks to the node just before that position (index - 1) and links the new node in
     * between that node and its successor. O(N) to find the spot, O(1) to link it.
     */
    public void insertAtIndex(int index, T data) {
        Node<T> newNode = new Node<>(data);
        // Inserting at index 0 is the same as addFirst.
        if (index == 0) {
            newNode.next = this.head;
            this.head = newNode;
            return;
        }

        // Find the node that comes just before the target position.
        Node<T> currentNode = this.head;
        int currentIndex = 0;

        while (currentIndex < index - 1) {
            currentNode = currentNode.next;
            currentIndex ++;
        }
        // Order matters: link the new node to the rest of the list first, then link the previous node to it.
        newNode.next = currentNode.next;
        currentNode.next = newNode;
    }
}
