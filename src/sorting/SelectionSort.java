package sorting;

import java.util.Arrays;

/**
 * Selection Sort.
 *
 * <p>Purpose: compare against Bubble Sort. Both are O(N^2), but Selection Sort does at most
 * one swap per pass (N-1 swaps total), so in practice it does about half the work.
 * On each pass it finds the smallest value in the unsorted part and swaps it into place.
 *
 * <ul>
 *   <li>Time: O(N^2) in every case (it always scans the whole unsorted part)</li>
 *   <li>Space: O(1), sorts in place</li>
 * </ul>
 */
public class SelectionSort {
    public static void main(String[] args) {
        int [] nums = {4, 2, 7, 1, 3};
        selectionSort(nums);
        System.out.println(Arrays.toString(nums));
    }

    static void selectionSort(int [] nums) {
        // Everything left of i is already sorted.
        for (int i = 0; i < nums.length; i ++) {
            // Find the index of the smallest value in nums[i..end].
            int lowestNumberIndex = i;
            for (int j = i + 1; j < nums.length; j ++) {
                if (nums[j] < nums[lowestNumberIndex]) {
                    lowestNumberIndex = j;
                }
            }

            // Swap it into position i (skip if it is already there).
            if (lowestNumberIndex != i) {
                int temp = nums[i];
                nums[i] = nums[lowestNumberIndex];
                nums[lowestNumberIndex] = temp;
            }
        }
    }
}
