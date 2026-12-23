package interview;

import java.util.HashSet;
import java.util.Set;

/**
 * Diagnostic exercises: two LeetCode-style array problems that use different patterns.
 * <ul>
 *   <li>{@link #longestConsecutive}: use a hash set for O(1) lookups.</li>
 *   <li>{@link #minSubArrayLen}: sliding window with two pointers.</li>
 * </ul>
 */
public class Diagnostic {

    /**
     * Longest Consecutive Sequence (LeetCode 128).
     * Given an unsorted array, return the length of the longest run of consecutive integers
     * (e.g. [100, 4, 200, 1, 3, 2] -> 4, for 1-2-3-4), in O(N) time and without sorting.
     *
     * <p>Idea: put every number in a set. A number only starts a sequence if {@code num - 1}
     * is not in the set. Only from those starting points, count up while {@code num + 1}
     * exists. Each number is counted in at most one run, so the total work is O(N).
     *
     * <p>Time: O(N). Space: O(N).
     */
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        // The set removes duplicates and gives O(1) "contains" checks.
        Set<Integer> numSet = new HashSet<>();
        int longest = 0;
        for (int num: nums) {
            numSet.add(num);
        }

        for (int num : numSet) {
            int counter = 1;
            int lastNum = num + 1;
            // Only count from the start of a sequence (no predecessor), so no run is counted twice.
            if (!numSet.contains(num - 1)) {
                while (numSet.contains(lastNum)) {
                    counter ++;
                    lastNum ++;
                }
                longest = Math.max(counter, longest);
            }
        }

        return longest;
    }

    /**
     * Minimum Size Subarray Sum (LeetCode 209).
     * Return the length of the shortest contiguous subarray whose sum is &gt;= target,
     * or 0 if no such subarray exists. The numbers are positive.
     *
     * <p>Idea (sliding window): the window is {@code nums[left..right-1]} and its total is
     * {@code sum}. Grow it to the right while the sum is too small. When it reaches the
     * target, record its length and shrink it from the left to look for a shorter one.
     * Because all numbers are positive, moving a pointer only ever changes the sum in one
     * direction. That is why each pointer moves forward at most N times.
     *
     * <p>The second loop handles the end of the array: {@code right} cannot grow anymore,
     * but shrinking from the left may still give shorter valid windows.
     *
     * <p>Time: O(N). Space: O(1).
     */
    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int right = 0; // exclusive end of the window
        int sum = 0;
        int min = Integer.MAX_VALUE;

        while (right < nums.length && left < nums.length) {
            if (sum < target) {
                // Window too small: grow it to the right.
                sum += nums[right];
                right ++;
            } else {
                // Valid window: record its length, then shrink it from the left.
                min = Math.min(min, right - left);
                sum -= nums[left];
                left ++;
            }
        }

        // right reached the end: keep shrinking from the left while the window stays valid.
        while (left < nums.length) {
            if (sum >= target) {
                min = Math.min(min, right - left);
                sum -= nums[left];
            }
            left ++;
        }

        // MAX_VALUE means no window ever reached the target.
        return min == Integer.MAX_VALUE ? 0 : min;
    }

    public static void main(String[] args) {
        // No subarray of {1,1,1,1} reaches 5, so the expected output is 0.
        int [] nums = {1, 1, 1, 1};
        int target = 5;

        System.out.println(minSubArrayLen(target, nums));
    }
}
