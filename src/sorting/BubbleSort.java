package sorting;

import java.util.Arrays;

/**
 * Bubble Sort.
 *
 * <p>Purpose: practice the simplest comparison-based sort and see why it is O(N^2).
 * Each pass walks through the array swapping adjacent elements that are out of order,
 * which "bubbles" the largest remaining value to the end. After every pass the last
 * position is final, so the unsorted range shrinks by one.
 *
 * <ul>
 *   <li>Time: O(N^2) worst/average, O(N) best (already sorted, thanks to the {@code sorted} flag)</li>
 *   <li>Space: O(1), sorts in place</li>
 * </ul>
 */
public class BubbleSort {
    public static void main(String[] args) {
        int [] list = {4, 2, 7, 1, 3};
        bubbleSort(list);
        System.out.println(Arrays.toString(list));
    }

    static void bubbleSort (int [] list) {
        // Assume sorted until a swap proves otherwise; a pass with no swaps ends the loop early.
        boolean sorted = false;
        // Index of the last element still in the unsorted part of the array.
        int lastIndex = list.length - 1;
        int temp;
        while (!sorted) {
            sorted = true;
            for (int i = 0; i < lastIndex; i ++) {
                // Swap adjacent elements that are out of order.
                if (list[i] > list [i + 1]) {
                    temp = list[i];
                    list[i] = list [i + 1];
                    list[i + 1] = temp;
                    sorted = false;
                }
            }
            // The largest remaining value has bubbled to lastIndex; no need to check it again.
            lastIndex --;
        }

    }
}
