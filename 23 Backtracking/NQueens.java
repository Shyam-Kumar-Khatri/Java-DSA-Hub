public class NQueens {
    static int N = 4; // Number of queens and size of the board (4x4)

    // Utility function to print the current board configuration
    static void printBoard(int board[][]) {
        for (int[] row : board) {
            for (int col : row)
                System.out.print(col + " "); // 1 represents a queen, 0 represents empty cell
            System.out.println();
        }
    }

    // Function to check if a queen can be safely placed at board[row][col]
    static boolean isSafe(int board[][], int row, int col) {
        // Check left side of current row
        for (int i = 0; i < col; i++)
            if (board[row][i] == 1)
                return false;

        // Check upper diagonal on left side
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--)
            if (board[i][j] == 1)
                return false;

        // Check lower diagonal on left side
        for (int i = row, j = col; i < N && j >= 0; i++, j--)
            if (board[i][j] == 1)
                return false;

        // If no queen is attacking the position, return true
        return true;
    }

    // Recursive utility function to solve N-Queens problem using backtracking
    static boolean solveNQUtil(int board[][], int col) {
        // Base Case: If all queens are placed (i.e., we reached beyond last column)
        if (col >= N)
            return true;

        // Try placing a queen in every row of the current column
        for (int i = 0; i < N; i++) {
            // Check if placing a queen at board[i][col] is safe
            if (isSafe(board, i, col)) {
                // Place the queen
                board[i][col] = 1;

                // Move to next column and try placing the rest of the queens
                if (solveNQUtil(board, col + 1))
                    return true; // If placing next queens is successful, return true

                // BACKTRACK: If placing queen here doesn’t lead to a solution
                board[i][col] = 0; // Remove the queen (undo choice)
            }
        }

        // If queen can't be placed in any row of this column, return false
        return false;
    }

    // Main method
    public static void main(String[] args) {
        int[][] board = new int[N][N]; // Initialize an empty 4x4 board with 0s

        // Start placing queens from column 0
        if (!solveNQUtil(board, 0)) {
            System.out.println("No solution exists");
        } else {
            // If a solution is found, print the board
            printBoard(board);
        }
    }
}
