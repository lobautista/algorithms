package datastructures.queue;

/**
 * Manual test for {@link Queue}.
 *
 * <p>Purpose: enqueue 10 elements, which passes the initial capacity of 8 and forces a
 * resize, then alternate read/dequeue to check the FIFO order (1, 2, 3, ... 10).
 *
 * <p>Expected: each read/dequeue pair prints the same number twice, from 1 up to 10, and the
 * queue ends empty.
 */
public class QueueDemo {
    public static void main(String[] args) {
        Queue<Integer> queue = new Queue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.enqueue(5);
        queue.enqueue(6);
        queue.enqueue(7);
        queue.enqueue(8);
        queue.enqueue(9);
        queue.enqueue(10);

        System.out.println(queue.read());
        System.out.println(queue.dequeue());
        System.out.println(queue.read());
        System.out.println(queue.dequeue());
        System.out.println(queue.read());
        System.out.println(queue.dequeue());
        System.out.println(queue.read());
        System.out.println(queue.dequeue());
        System.out.println(queue.read());
        System.out.println(queue.dequeue());
        System.out.println(queue.read());
        System.out.println(queue.dequeue());
        System.out.println(queue.read());
        System.out.println(queue.dequeue());
        System.out.println(queue.read());
        System.out.println(queue.dequeue());
        System.out.println(queue.read());
        System.out.println(queue.dequeue());
        System.out.println(queue.read());
        System.out.println(queue.dequeue());
    }
}
