package matrix;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Matrix (2D array) traversal and manipulation drills.
 *
 * <p>Purpose: get comfortable with the index arithmetic behind most grid problems.
 * {@code matrix[row][col]}: {@code row} moves down, {@code col} moves right.
 * The exercises go from simple traversals (rows, columns, diagonals, border, spiral),
 * to neighbor and direction exploration (the base for BFS/DFS in {@code graphs}),
 * to in-place transformations (transpose, reflect, rotate, set zeroes).
 *
 * <p>Uncomment the calls you want in {@code main}; the sample matrices cover square, jagged,
 * rectangular and zero-containing shapes.
 */
public class Matrix {
    /** Row-major traversal: left to right, top to bottom. This is how Java stores 2D arrays. */
    private static void printMatrixByRow(int [][] matrix) {
        System.out.println("Imprimir por file");
        for (int row = 0; row < matrix.length; row ++) {
            for (int column = 0; column < matrix[row].length; column ++) {
                System.out.println(matrix[row][column]);
            }
        }
    }

    /** Column-major traversal: swap the loops so the outer loop moves across columns. Assumes every row has the same length. */
    private static void printByColumn(int [][] matrix) {
        for (int col = 0; col < matrix[0].length; col ++) {
            for (int row = 0; row < matrix.length; row ++) {
                System.out.println(matrix[row][col]);
            }
        }
    }

    /**
     * Column-major traversal of a jagged matrix (rows can have different lengths). First find
     * the widest row, then skip rows that are too short for the current column.
     */
    private static void printByColumnJagged(int[][] matrix) {
        int maxColumns = 0;

        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row].length > maxColumns) {
                maxColumns = matrix[row].length;
            }
        }

        for (int col = 0; col < maxColumns; col++) {
            for (int row = 0; row < matrix.length; row++) {
                if (col < matrix[row].length) {
                    System.out.println(matrix[row][col]);
                }
            }
        }
    }

    /** Main diagonal (top-left to bottom-right): the cells where row == col. Square matrix only. */
    private static void printByFirstDiagonal(int [][] matrix) {
        for (int i = 0; i < matrix.length; i ++) {
            System.out.println(matrix[i][i]);
        }
    }

    /** Anti-diagonal (top-right to bottom-left): the cells where row + col == n - 1. Square matrix only. */
    private static void printBySecondDiagonal(int [][] matrix) {
        //int col = matrix[0].length - 1;
        //for (int row = 0; row < matrix.length; row ++) {
        //    System.out.println(matrix[row][col]);
        //    col --;
        //}

        /*
        [0, 3] = 3 (n-1)
        [1, 2] = 3 (n-1)
        [2, 1] = 3 (n-1)
        [3, 0] = 3 (n-1)

        raw + col = n - 1
        col = n - 1 - row
        */

        for (int row = 0; row < matrix.length; row ++) {
            int col = matrix.length - 1 - row;
            System.out.println(matrix[row][col]);
        }
    }

    /** Every cell that is on neither diagonal: combines the two diagonal conditions and negates them. */
    private static void printExcludingDiagonals(int [][] matrix) {
        for (int row = 0; row < matrix.length; row ++) {
            for (int col = 0; col < matrix[row].length; col ++) {
                if (!(col == row || col == matrix.length - 1 - row)) {
                    System.out.println(matrix[row][col]);
                }
            }
        }
    }

    /** Border cells, version 1: skip ("continue") every cell that is strictly inside the matrix. */
    private static void printBorderNumbers(int [][] matrix) {
        for (int row = 0; row < matrix.length; row ++) {
            for (int col = 0; col < matrix[row].length; col ++) {
                if (row > 0
                        && col > 0
                        && row < matrix.length - 1
                        && col < matrix[row].length - 1) {
                    continue;
                }
                System.out.println(matrix[row][col]);
            }
        }
    }

    /** Border cells, version 2: print a cell if it is in the first or last row, or the first or last column. */
    private static void printBorderNumbers2(int [][] matrix) {
        for (int row = 0; row < matrix.length; row ++) {
            for (int col = 0; col < matrix[row].length; col ++) {
                if (row == 0
                        || col == 0
                        || row == matrix.length - 1
                        || col == matrix[row].length - 1) {
                    System.out.println(matrix[row][col]);
                }

            }
        }
    }

    /**
     * Prints the outer ring clockwise using one moving (row, col) cursor: right, down, left, up.
     * After each leg the cursor has gone one step too far, so it steps back before turning.
     */
    private static void printClock(int [][] matrix) {
        int row = 0;
        int col = 0;
        while (col < matrix[0].length) {
            System.out.println(matrix[row][col]);
            col ++;
        }
        row ++;
        col --;
        while (row < matrix.length) {
            System.out.println(matrix[row][col]);
            row ++;
        }
        row --;
        col --;
        while (col >= 0) {
            System.out.println(matrix[row][col]);
            col --;
        }
        row --;
        col ++;
        while (row > 0) {
            System.out.println(matrix[row][col]);
            row --;
        }
    }

    /**
     * Prints the outer ring clockwise with four boundaries (top, right, bottom, left) instead of a cursor.
     * This is cleaner than {@link #printClock} and is the building block of {@link #printSpiral}.
     */
    private static void printAround(int [][] matrix) {
        int top = 0;
        int right = matrix[0].length - 1;
        int bottom = matrix.length - 1;
        int left = 0;

        for (int col = left; col <= right; col ++) {
            System.out.println(matrix[top][col]);
        }
        for (int row = top + 1; row <= bottom; row ++) {
            System.out.println(matrix[row][right]);
        }
        for (int col = right; col >= left; col --) {
            System.out.println(matrix[bottom][col]);
        }
        for (int row = bottom - 1; row > top; row -- ) {
            System.out.println(matrix[row][left]);
        }
    }

    /**
     * Spiral order (LeetCode 54). Repeats {@link #printAround} and moves all four boundaries
     * one step inward after each ring. The {@code top < bottom} and {@code left < right} guards
     * stop a single remaining row or column from being printed twice.
     */
    private static void printSpiral(int [][] matrix) {
        int top = 0;
        int bottom = matrix.length - 1;
        int right = matrix[0].length - 1;
        int left = 0;

        while (top <= bottom && left <= right) {
            for (int col = left; col <= right; col ++) {
                System.out.println(matrix[top][col]);
            }
            for (int row = top + 1; row <= bottom; row ++) {
                System.out.println(matrix[row][right]);
            }
            if (top < bottom) {
                for (int col = right - 1; col >= left; col --) {
                    System.out.println(matrix[bottom][col]);
                }
            }

            if (left < right) {
                for (int row = bottom - 1; row > top; row -- ) {
                    System.out.println(matrix[row][left]);
                }
            }

            top ++;
            bottom --;
            right --;
            left ++;
        }
    }

    /** The 4 neighbors (up, down, right, left) with no bounds check: throws on edge cells. */
    private static void printNeighbor (int [][] matrix, int row, int col) {
        System.out.println(matrix[row - 1][col]);
        System.out.println(matrix[row + 1][col]);
        System.out.println(matrix[row][col + 1]);
        System.out.println(matrix[row][col - 1]);
    }

    /** The 4 neighbors, checking each one against the matrix borders before reading it. */
    private static void printNeighbor2(int [][] matrix, int row, int col) {
        int top = row - 1;
        int bottom = row + 1;
        int left = col - 1;
        int right = col + 1;
        int topBorder = 0;
        int bottomBorder = matrix.length - 1;
        int rightBorder = matrix[0].length - 1;
        int leftBorder = 0;

        if (top >= topBorder) {
            System.out.println(matrix[top][col]);
        }
        if (bottom <= bottomBorder) {
            System.out.println(matrix[bottom][col]);
        }
        if (right <= rightBorder) {
            System.out.println(matrix[row][right]);
        }
        if (left >= leftBorder) {
            System.out.println(matrix[row][left]);
        }
    }

    /**
     * The 4 neighbors using a {@code directions} array of {row, col} offsets. One loop and one
     * bounds check replace four if-statements. This is the pattern BFS and DFS use.
     */
    private static void printNeighbor3(int [][] matrix, int row, int col){
        int [][] directions = {
                {-1, 0},
                {1, 0},
                {0, 1},
                {0, -1}
        };
        for (int [] direction: directions) {
            int newRow = row + direction[0];
            int newCol = col + direction[1];
            if ((newRow >= 0 && newRow < matrix.length)
            && (newCol >= 0 && newCol < matrix[0].length)) {
                System.out.println(matrix[newRow][newCol]);
            }

        }
    }

    /** Walks from (row, col) in one direction, e.g. {0, 1} = right, until it leaves the matrix. The start cell is not printed. */
    private static void printDirection(int [][] matrix, int row, int col, int [] direction) {
        row += direction[0];
        col += direction[1];
        while (row >= 0 && row < matrix.length
                && col >= 0 && col < matrix[row].length) {
            System.out.println(matrix[row][col]);
            row += direction[0];
            col += direction[1];
        }
    }

    /**
     * Walks to the edge in all 8 directions (4 straight and 4 diagonal) from (row, col), like
     * the moves of a chess queen. Useful for N-Queens or tic-tac-toe style checks.
     */
    private static void printDirections(int [][] matrix, int row, int col) {
        int [][] directions = {
                {-1, 0},
                {1, 0},
                {0, 1},
                {0, -1},
                {-1, -1},
                {-1, 1},
                {1, -1},
                {1, 1}
        };
        for (int [] direction : directions) {
            int newRow = row + direction[0];
            int newCol = col + direction[1];
            while (newRow >= 0 && newRow < matrix.length
            && newCol >= 0 && newCol < matrix[newRow].length) {
                System.out.println(matrix[newRow][newCol]);
                newRow += direction[0];
                newCol += direction[1];
            }
        }
    }

    /** Transpose into a new matrix: cell (row, col) moves to (col, row), so an R x C matrix becomes C x R. */
    private static int[][] transpose(int [][] matrix) {
        int [][] newMatrix = new int [matrix[0].length][matrix.length];
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col ++) {
                newMatrix[col][row] = matrix[row][col];
            }
        }
        return newMatrix;
    }

    /**
     * Transpose in place (square matrix only). Swaps only the cells above the main diagonal
     * ({@code col = row + 1}). Visiting the whole matrix would swap every pair twice and undo the work.
     */
    private static void transposeInPlace (int [][] matrix) {
        int temp;
        for (int row = 0; row < matrix.length; row ++) {
            for (int col = row + 1; col < matrix[row].length; col ++) {
                temp = matrix[col][row];
                matrix[col][row] = matrix[row][col];
                matrix[row][col] = temp;
            }
        }
    }

    /** Mirrors each row left to right: swaps col with (length - 1 - col), stopping at the middle. */
    private static void reflectHorizontally (int [][] matrix) {
        for (int row = 0; row < matrix.length; row ++) {
            for (int col = 0; col < matrix[row].length / 2; col ++) {
                int newCol = matrix[row].length - 1 - col;
                int temp = matrix[row][col];
                matrix[row][col] = matrix[row][newCol];
                matrix[row][newCol] = temp;
            }
        }
        System.out.println("Done");
    }

    /**
     * Rotate 90 degrees clockwise in place (LeetCode 48). Rotating is the same as transposing
     * and then reflecting each row horizontally. Square matrix only. O(N^2) time, O(1) extra space.
     */
    private static void rotate90ClockWise (int [][] matrix) {
        int temp;
        for (int row = 0; row < matrix.length; row ++) {
            for (int col = row + 1; col < matrix[row].length; col ++) {
                temp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = temp;
            }
        }

        for (int row = 0; row < matrix.length; row ++) {
            for (int col = 0; col < matrix[row].length / 2; col ++) {
                int newCol = matrix[row].length - 1 - col;
                temp = matrix[row][col];
                matrix[row][col] = matrix[row][newCol];
                matrix[row][newCol] = temp;
            }
        }
    }

    /**
     * Set Matrix Zeroes (LeetCode 73), version 1: O(R + C) extra space.
     * Pass 1 records which rows and columns contain a 0. Pass 2 zeroes those rows and columns.
     * Two passes are needed: zeroing during the scan would create new zeroes that spread too far.
     */
    private static void setMatrixZeroes(int [][] matrix) {
        Set<Integer> rows = new HashSet<>();
        Set<Integer> cols = new HashSet<>();
        for (int row = 0; row < matrix.length; row ++) {
            for (int col = 0; col < matrix[row].length; col ++) {
                if (matrix[row][col] == 0) {
                    rows.add(row);
                    cols.add(col);
                }
            }
        }

        for (int row = 0; row < matrix.length; row ++) {
            for (int col = 0; col < matrix[row].length; col ++) {
                if (rows.contains(row) || cols.contains(col)) {
                    matrix[row][col] = 0;
                }
            }
        }
    }

    /**
     * Set Matrix Zeroes, version 2: O(1) extra space.
     * The first row and first column are used as the "marker" arrays instead of the two sets.
     * Their own original state is saved first in two booleans, because the markers would
     * overwrite it. Then the inner cells are zeroed from the markers, and finally the first
     * row and column are zeroed if they had a 0 originally.
     */
    private static void setMatrixZeroes2(int [][] matrix) {
        boolean firstRowContainsZeroes = false;
        boolean firstColumnContainsZeroes = false;
        for (int num: matrix[0]) {
            if (num == 0) {
                firstRowContainsZeroes = true;
            }
        }

        for (int [] row: matrix) {
            if (row[0] == 0) {
                firstColumnContainsZeroes = true;
            }
        }

        for (int row = 0; row < matrix.length; row ++) {
            for (int col = 0; col < matrix[0].length; col ++) {
                if (matrix[row][col] == 0) {
                    matrix[0][col] = 0;
                    matrix[row][0] = 0;
                }
            }
        }

        for (int row = 1; row < matrix.length; row ++) {
            for (int col = 1; col < matrix[0].length; col ++){
                if (matrix[0][col] == 0 || matrix[row][0] == 0) {
                    matrix[row][col] = 0;
                }
            }
        }

        if (firstRowContainsZeroes) {
            for (int col = 0; col < matrix[0].length; col ++) {
                matrix[0][col] = 0;
            }
        }

        if (firstColumnContainsZeroes) {
            for (int row = 0; row < matrix.length; row ++) {
                matrix[row][0] = 0;
            }
        }
    }

    public static void main(String[] args) {
        int [][] matrix1 = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int [][] matrix2 = {
                { 1,  2,  3,  4},
                { 5,  6,  7,  8},
                { 9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        int [][] matrix3 = {
                {1, 2, 3},
                {4, 5},
                {6, 7, 8, 9}
        };

        int[][] matrix4 = {
                { 1,  2,  3,  4,  5},
                { 6,  7,  8,  9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };

        int [][] matrix5 = {
                {1, 2, 3},
                {4, 5, 6}
        };

        int [][] matrix6 = {
                {1, 1, 0, 1},
                {1, 1, 1, 1},
                {1, 1, 1, 1}
        };

        int [][] matrix7 = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        int [][] matrix8 = {
                {1, 0, 1},
                {1, 1, 1},
                {1, 1, 1}
        };
        int [][] matrix9 = {
                {1, 1, 1, 1},
                {1, 1, 0, 1},
                {1, 1, 1, 1}
        };

        //printSpiral(matrix2);
        //printDirection(matrix4, 2, 2, new int []{0, 1});
        //printDirection(matrix4, 2, 2, new int[]{-1, 0});
        //printDirection(matrix4, 2, 2, new int[]{1, 1});
        setMatrixZeroes2(matrix9);
    }
}
