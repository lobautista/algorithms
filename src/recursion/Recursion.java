package recursion;

/**
 * Recursion fundamentals.
 *
 * <p>Purpose: practice the two parts of every recursive function, the <b>base case</b>
 * (when to stop) and the <b>recursive case</b> (a smaller version of the same problem).
 * It also shows how putting the work before or after the recursive call changes the
 * order of execution.
 *
 * <p>Grid DFS problems (flood fill, number of islands, max area) are in {@code graphs.GridDfs}.
 */
public class Recursion {
    /**
     * Prints n, n-1, ..., 1. The print happens <b>before</b> the recursive call, so values come
     * out in the order the calls are made (counting down).
     */
    private static void printDown(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        printDown(n - 1);
    }

    /**
     * Prints 1, 2, ..., n. The print happens <b>after</b> the recursive call, so it runs
     * while the call stack unwinds (counting up).
     */
    private static void printUp(int n) {
        if (n == 0) {
            return;
        }
        printUp(n - 1);
        System.out.println(n);
    }

    /**
     * Sum of an array by recursion: sum(i) = nums[i] + sum(i + 1). The base case is an index
     * past the end, which adds 0. O(N) time and O(N) call stack depth.
     */
    private static int sum (int [] nums, int index) {
        if (index >= nums.length) {
            return 0;
        }
        return nums[index] + sum(nums, index + 1);
    }

    /**
     * N-th Fibonacci number, written the naive way: fib(n) = fib(n-1) + fib(n-2).
     * Each call branches into two and recomputes the same values many times, so it is
     * O(2^N). This is the classic example that motivates memoization or dynamic programming.
     */
    private static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        //printDown(5);
        //printUp(5);
        //int [] nums = { 2, 4, 6, 8 };
        //System.out.println(sum(nums, 0));
        //System.out.println(fibonacci(6));
    }
}
