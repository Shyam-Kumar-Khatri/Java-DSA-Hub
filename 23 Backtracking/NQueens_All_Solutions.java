public class NQueens_All_Solutions {
    static int N = 4; // Change this for different board sizes
    static int solutionCount = 0;

    static void printBoard(int board[][]) {
        System.out.println("Solution " + (++solutionCount) + ":");
        for (int[] row : board) {
            for (int col : row)
                System.out.print(col + " ");
            System.out.println();
        }
        System.out.println();
    }

    static boolean isSafe(int board[][], int row, int col) {
        // Check same row to the left
        for (int i = 0; i < col; i++)
            if (board[row][i] == 1)
                return false;

        // Check upper-left diagonal
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--)
            if (board[i][j] == 1)
                return false;

        // Check lower-left diagonal
        for (int i = row, j = col; i < N && j >= 0; i++, j--)
            if (board[i][j] == 1)
                return false;

        return true;
    }

    static void solveNQUtil(int board[][], int col) {
        // Base case: All queens are placed
        if (col >= N) {
            printBoard(board);
            return; // Do NOT stop here — continue backtracking for more solutions
        }

        for (int i = 0; i < N; i++) {
            if (isSafe(board, i, col)) {
                board[i][col] = 1;           // Place queen
                solveNQUtil(board, col + 1); // Recurse to next column
                board[i][col] = 0;           // Backtrack
            }
        }
    }

    public static void main(String[] args) {
        int[][] board = new int[N][N];
        solveNQUtil(board, 0);

        if (solutionCount == 0) {
            System.out.println("No solution exists");
        } else {
            System.out.println("Total Solutions Found: " + solutionCount);
        }
    }
}
