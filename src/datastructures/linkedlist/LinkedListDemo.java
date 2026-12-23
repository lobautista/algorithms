package datastructures.linkedlist;

/**
 * Manual test for {@link LinkedList}.
 *
 * <p>Purpose: build the list "Once upon a time" with the O(1) {@code addLastV2}, read
 * every index, then use {@code insertAtIndex} to add "Hi" at the end (index 4, right after
 * the last node) and read the list again.
 */
public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();

        linkedList.addLastV2("Once");
        linkedList.addLastV2("upon");
        linkedList.addLastV2("a");
        linkedList.addLastV2("time");

        System.out.println(linkedList.read(0));
        System.out.println(linkedList.read(1));
        System.out.println(linkedList.read(2));
        System.out.println(linkedList.read(3));

        System.out.println();

        linkedList.insertAtIndex(4, "Hi");

        System.out.println();
        System.out.println(linkedList.read(0));
        System.out.println(linkedList.read(1));
        System.out.println(linkedList.read(2));
        System.out.println(linkedList.read(3));
        System.out.println(linkedList.read(4));
    }
}
