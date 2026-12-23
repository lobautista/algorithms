package sorting;

import java.util.Arrays;

/**
 * Insertion Sort.
 *
 * <p>Purpose: learn the sort that adapts to its input. It takes each element out ("temp"),
 * shifts larger elements in the sorted part one step right, and drops the element into the
 * gap. On nearly sorted data it does very few shifts, which is why it can beat Selection Sort
 * in the average and best cases even though both are O(N^2) in the worst case.
 *
 * <ul>
 *   <li>Time: O(N^2) worst, O(N) best (already sorted)</li>
 *   <li>Space: O(1), sorts in place</li>
 * </ul>
 */
public class InsertionSort {
    public static void main(String[] args) {
        int [] nums = {4, 2, 7, 1, 3};
        insertionSort(nums);
        System.out.println(Arrays.toString(nums));
    }

    static void insertionSort (int [] nums) {
        // nums[0..i-1] is sorted; insert nums[i] into it.
        for (int i = 1; i < nums.length; i ++) {
            // Take the current value out, leaving a "gap" at index i.
            int temp = nums[i];
            int position = i - 1;
            // Shift values bigger than temp one step right until temp's spot is found.
            while (position >= 0) {
                if (nums[position] > temp) {
                    nums[position + 1] = nums[position];
                    position --;
                } else {
                    break;
                }
                // Write temp into the gap.
                // NOTE: this line is inside the while loop, so it runs after every shift.
                // The result is still correct but does extra writes; the textbook version
                // writes temp once, after the loop ends.
                nums[position + 1] = temp;
            }
        }
    }
}
