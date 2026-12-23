package interview;

import java.util.Arrays;

/**
 * Interview exercise: minimize an addition expression by adding parentheses.
 * This is similar to LeetCode 2232, "Minimize Result by Adding Parentheses to Expression".
 *
 * <p>Problem: given an expression "A+B" (e.g. "135+183"), add one pair of parentheses with
 * '(' somewhere in A and ')' somewhere in B. Digits outside the parentheses multiply the
 * result, for example "1(35+18)3" = 1 * (35 + 18) * 3. Return the smallest possible value.
 *
 * <p>Approach used here: brute force over the split points in two passes.
 * <ol>
 *   <li>Move '(' through the left number. For each position, move ')' through the right
 *       number, and multiply by the digits of B left outside the parentheses.</li>
 *   <li>The same in reverse: move ')' through the right number. For each position, move '('
 *       through the left number, and multiply by the digits of A left outside the parentheses.</li>
 * </ol>
 *
 * <p>NOTE (left as written, work in progress):
 * <ul>
 *   <li>Each pass multiplies by only one side, so splits with digits outside the parentheses
 *       on both sides (like 1(35+18)3) are never tried.</li>
 *   <li>The first pass uses {@code right}, which is the length of the right number, as the
 *       end index into the left number. This only works when both numbers have the same
 *       length.</li>
 * </ul>
 * The full solution tries every (i, j) pair:
 * {@code prefix(A,i) * (suffix(A,i) + prefix(B,j)) * suffix(B,j)}, with an empty part counting as 1.
 */
public class SmallestSum {

    //Receive a string which content is a sun expression, e.g. 135 + 183
    private static int smallestSum(String expression) {
        // "[+]" because a bare "+" is a special character in regular expressions.
        String [] nums = expression.split("[+]");
        String leftNum = nums[0];
        String rightNum = nums[1];
        // right = end index (exclusive) of the part of the right number inside the parentheses.
        int right = nums[1].length();
        // left = start index of the part of the left number inside the parentheses.
        int left = 0;
        int smallestRes = Integer.MAX_VALUE;
        int newLeftNum;
        int newRightNum;
        int res;
        // Pass 1: digits of the right number left outside the parentheses act as the multiplier.
        while (left < leftNum.length()) {
            int multiplier = 1;
            newLeftNum = Integer.parseInt(leftNum.substring(left, right));
            while (right >= 1) {
                newRightNum = Integer.parseInt(rightNum.substring(0, right));
                res = (newLeftNum + newRightNum) * multiplier;
                smallestRes = Math.min(res, smallestRes);
                right --;
                // Digits now outside the ')' become the multiplier for the next candidate.
                multiplier = Integer.parseInt(rightNum.substring(right));
            }
            right = rightNum.length();
            left ++;
        }
        left = 0;

        // Pass 2: digits of the left number left outside the parentheses act as the multiplier.
        while (right >= 1) {
            int multiplier = 1;
            newRightNum = Integer.parseInt(rightNum.substring(left, right));
            while (left < leftNum.length()) {
                newLeftNum = Integer.parseInt(leftNum.substring(left));
                res = (newLeftNum + newRightNum) * multiplier;
                smallestRes = Math.min(res, smallestRes);
                left ++;
                // Digits now before the '(' become the multiplier for the next candidate.
                multiplier = Integer.parseInt(leftNum.substring(0, left));
            }
            left = 0;
            right --;
        }

        return smallestRes;
    }

    public static void main(String[] args) {
        System.out.println(smallestSum("135+183"));
    }
}
