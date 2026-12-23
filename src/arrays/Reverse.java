package arrays;

import java.util.Arrays;

/**
 * Rotate an array k steps to the right, in place, with the reversal trick.
 *
 * <p>Purpose: rotate without an extra array. Reversing the whole array moves the last k
 * elements to the front, but in reverse order. Reversing each of the two parts again puts
 * them back in their original order:
 * <pre>
 *   [1 2 3 4 5 6 7 8], k = 2
 *   reverse all      -> [8 7 6 5 4 3 2 1]
 *   reverse [0, k-1] -> [7 8 6 5 4 3 2 1]
 *   reverse [k, n-1] -> [7 8 1 2 3 4 5 6]
 * </pre>
 * {@code k %= n} handles k larger than the array (rotating by n changes nothing).
 *
 * <p>Time: O(N). Space: O(1). (LeetCode 189, "Rotate Array".)
 */
public class Reverse {
    public static void rotate(int [] arr, int k) {
        int n = arr.length;
        k %= n;
        reverse(arr, 0, arr.length - 1);
        reverse(arr, 0, k -1);
        reverse(arr, k, n - 1);
    }

    /** Reverses arr[left..right] in place with two pointers that move toward each other. */
    private static void reverse(int [] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left ++;
            right --;
        }
    }

    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        rotate(arr, 2);
        System.out.println(Arrays.toString(arr));
    }
}
