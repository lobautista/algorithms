package graphs;

/**
 * Depth-first search (DFS) on a grid, written with recursion.
 *
 * <p>Purpose: learn the recursive DFS template for 2D grids and apply it to classic
 * "connected regions" problems. Every helper has the same shape:
 * <ol>
 *   <li>Base case: return if the cell is outside the grid or is not part of the region.</li>
 *   <li>Mark the cell (visited array, or overwrite its value) so it is not visited again.</li>
 *   <li>Recurse into the 4 neighbors: up, down, left, right.</li>
 * </ol>
 * Compare with {@link MatrixBfs}, which explores the same grid level by level with a queue.
 *
 * <p>All problems run in O(rows * cols) time. The recursion depth can reach O(rows * cols)
 * in the worst case.
 */
public class GridDfs {
    /**
     * Generic DFS over the cells equal to 1, using a {@code visited} matrix.
     *
     * <p>NOTE (left as written): the guard is inverted. The body runs when the cell is
     * out of bounds or already visited, which can throw ArrayIndexOutOfBoundsException.
     * The intended pattern is: if (out of bounds || visited || value != 1) return; then mark
     * the cell and recurse, as in {@link #floodFillDfs}.
     */
    private static void dfs(int [][] matrix, boolean [][] visited, int row, int col) {
        if (row < 0
        || row >= matrix.length
        || col < 0
        || col >= matrix[0].length
        || visited[row][col]
        || matrix[row][col] != 1) {

            visited[row][col] = true;
            dfs(matrix, visited, row + 1, col);
            dfs(matrix, visited, row - 1, col);
            dfs(matrix, visited, row, col + 1);
            dfs(matrix, visited, row, col - 1);

        }
    }

    /**
     * Flood Fill (LeetCode 733). Like the paint-bucket tool: replace the color of the start
     * pixel and every pixel connected to it that has the same original color.
     *
     * <p>Early return when the old and new colors match. Without it, recolored cells would
     * still match {@code originalColor} and the recursion would never stop.
     */
    private static int [][] floodFill(int [][] image, int row, int col, int newColor) {
        int originalColor = image[row][col];
        if (originalColor == newColor) {
            return image;
        }
        floodFillDfs(image, row, col, originalColor, newColor);
        return image;
    }

    /** Recolors the cell and spreads to its neighbors. Recoloring also marks the cell as visited. */
    private static void floodFillDfs(int [][] image, int row, int col, int originalColor, int newColor) {
        if (row < 0
                || row >= image.length
                || col < 0
                || col >= image[0].length
                || image[row][col] != originalColor) {
            return;
        }
        image[row][col] = newColor;
        floodFillDfs(image, row + 1, col, originalColor, newColor);
        floodFillDfs(image, row - 1, col, originalColor, newColor);
        floodFillDfs(image, row, col + 1, originalColor, newColor);
        floodFillDfs(image, row, col - 1, originalColor, newColor);
    }

    /**
     * Sinks the whole island that contains (row, col) by turning its land '1' into water '0'.
     * Modifying the grid replaces the visited array.
     */
    private static void numberOfIslandsDfs(char [][] grid, int row, int col) {
        if (row < 0
                || row >= grid.length
                || col < 0
                || col >= grid[0].length
                || grid[row][col] == '0') {
            return;
        }
        grid[row][col] = '0';
        numberOfIslandsDfs(grid, row - 1, col);
        numberOfIslandsDfs(grid, row + 1, col);
        numberOfIslandsDfs(grid, row, col - 1);
        numberOfIslandsDfs(grid, row, col + 1);
    }

    /**
     * Number of Islands (LeetCode 200). Scans every cell; each '1' still on the map is a new
     * island. Count it, then sink the whole island with DFS so its other cells are not
     * counted again. Note: this changes the input grid.
     */
    private static int numberOfIslands(char [][] grid) {
        int islands = 0;
        for (int row = 0; row < grid.length; row ++) {
            for (int col = 0; col < grid[row].length; col ++) {
                if (grid[row][col] == '1') {
                    islands ++;
                    numberOfIslandsDfs(grid, row, col);
                }

            }
        }
        return islands;
    }

    /**
     * Max Area of Island (LeetCode 695). Same scan as {@link #numberOfIslands}, but the DFS
     * returns the size of the island it sinks, and the method keeps the largest one.
     */
    private static int maxArea(int [][] grid) {
        int max = 0;
        for (int row = 0; row < grid.length; row ++) {
            for (int col = 0; col < grid[row].length; col ++) {
                if (grid[row][col] == 1) {
                    max = Math.max(maxAreaDfs(grid, row, col), max);
                }
            }
        }
        return max;
    }

    /** Returns 1 (this cell) plus the area found in each of the 4 directions. Sinks the cells it visits. */
    private static int maxAreaDfs(int [][] grid, int row, int col) {
        if (row < 0
                || row >= grid.length
                || col < 0
                || col >= grid[0].length || grid[row][col] == 0) {
            return 0;
        }
        grid[row][col] = 0;
        return 1 + maxAreaDfs(grid, row - 1, col)
                + maxAreaDfs(grid, row + 1, col)
                + maxAreaDfs(grid, row, col - 1)
                + maxAreaDfs(grid, row, col + 1);
    }

    public static void main(String[] args) {
        int [][] image = {
                {1, 1, 1},
                {1, 1, 0},
                {1, 0, 1},

        };

        char [][] islands = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'},

        };

        int [][] islands2 = {
                {1, 1, 0, 0, 0},
                {1, 1, 0, 1, 1},
                {0, 0, 0, 1, 1},
                {1, 0, 0, 1, 0},
        };
        //floodFill(image, 1, 1,  2);
        //System.out.println(numberOfIslands(islands));
        System.out.println(maxArea(islands2));
    }
}
