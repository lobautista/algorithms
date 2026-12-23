package graphs;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Breadth-first search (BFS) on a grid, level by level.
 *
 * <p>Purpose: learn the BFS template for 2D grids. Starting from (row, col), it visits every
 * cell in rings of growing distance. "Level k" is the set of cells k steps away (moving up,
 * down, left, right). This is the base for shortest-path problems on unweighted grids,
 * such as "rotting oranges" or the shortest path in a maze.
 *
 * <p>Key ideas:
 * <ul>
 *   <li>A queue (FIFO) makes cells come out in the order they were found, so nearer cells
 *       are processed first.</li>
 *   <li>{@code levelSize = queue.size()} at the start of each loop isolates one level.</li>
 *   <li>Cells are marked visited when they are <b>enqueued</b>, not when they are polled.
 *       This keeps the same cell from being added twice.</li>
 *   <li>The {@code directions} array replaces four separate neighbor checks.</li>
 * </ul>
 *
 * <p>Time: O(rows * cols). Space: O(rows * cols) for {@code visited} and the queue.
 * This version visits every cell; the grid values are not used as walls.
 */
public class MatrixBfs {
    public static void bfs(int[][] grid, int row, int col) {
        boolean[][] visited = new boolean[grid.length][grid[0].length];

        // Each queue entry is a cell coordinate {row, col}.
        Queue<int[]> queue = new ArrayDeque<>();

        // Up, down, right, left.
        int[][] directions = {
                {-1, 0},
                {1, 0},
                {0, 1},
                {0, -1}
        };

        queue.offer(new int[]{row, col});
        visited[row][col] = true;

        // Distance from the starting cell.
        int level = 0;

        while (!queue.isEmpty()) {

            // Number of cells in the current level; cells added below belong to the next level.
            int levelSize = queue.size();

            System.out.print("Level " + level + ": ");

            for (int i = 0; i < levelSize; i++) {

                int[] current = queue.poll();

                int currentRow = current[0];
                int currentCol = current[1];

                System.out.print(
                        "(" + currentRow + "," + currentCol + ") "
                );

                for (int[] direction : directions) {

                    int newRow = currentRow + direction[0];
                    int newCol = currentCol + direction[1];

                    // Enqueue the neighbor only if it is inside the grid and not seen yet.
                    if (newRow >= 0
                            && newRow < grid.length
                            && newCol >= 0
                            && newCol < grid[0].length
                            && !visited[newRow][newCol]) {

                        visited[newRow][newCol] = true;
                        queue.offer(new int[]{newRow, newCol});
                    }
                }
            }

            System.out.println();
            level++;
        }
    }

    public static void main(String[] args) {
        int [][] matrix = {
                {1, 1, 1, 1},
                {1, 1, 1, 1},
                {1, 1, 1, 1},
                {1, 1, 1, 1}
        };

        bfs(matrix, 1, 1);
    }
}
