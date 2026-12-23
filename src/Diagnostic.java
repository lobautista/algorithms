import java.util.HashSet;
import java.util.Set;

public class Diagnostic {

    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        Set<Integer> numSet = new HashSet<>();
        int longest = 0;
        for (int num: nums) {
            numSet.add(num);
        }

        for (int num : numSet) {
            int counter = 1;
            int lastNum = num + 1;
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

    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int right = 0;
        int sum = 0;
        int min = Integer.MAX_VALUE;

        while (right < nums.length && left < nums.length) {
            if (sum < target) {
                sum += nums[right];
                right ++;
            } else {
                min = Math.min(min, right - left);
                sum -= nums[left];
                left ++;
            }
        }

        while (left < nums.length) {
            if (sum >= target) {
                min = Math.min(min, right - left);
                sum -= nums[left];
            }
            left ++;
        }

        return min == Integer.MAX_VALUE ? 0 : min;
    }

    public static void main(String[] args) {
        int [] nums = {1, 1, 1, 1};
        int target = 5;

        System.out.println(minSubArrayLen(target, nums));
    }
}
