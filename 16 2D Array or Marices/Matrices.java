import java.util.*;

public class Matrices {
    
    public static void inputMatrix(){
        // taking a matrix input
        int matrix[][] = new int[3] [3];
        int n = matrix.length, m = matrix[0].length;

        Scanner sc = new Scanner(System.in);
        // changing the rows
        for(int i=0; i<n; i++){
            // changing the columns
            for(int j=0; j<m; j++){
                matrix[i] [j] = sc.nextInt();
            }
        }
    }

    public static void outputMatrix(int matrix[][]){
        int n = matrix.length, m = matrix[0].length;
        // printing the matrix as output
        // changing the rows
        for(int i=0; i<n; i++){
            // changing the columns
            for(int j=0; j<m; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean search(int matrix[][], int key){
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j] == key){
                    System.out.print("fount at cell (" + i + "," + j + ")");
                    return true;
                }
            }
        }
        System.out.print("key is not found");
        return false;
    }

// 30-6-2023
    public static void printSpiral(int matrix[][]){
        int startRow = 0;
        int startCol = 0;
        int endRow = matrix.length-1;
        int endCol = matrix[0].length-1;

        while(startRow <= endRow && startCol <= endCol){
            // top
            for(int j=startCol; j<=endCol; j++){
                System.out.print(matrix[startRow][j] + " ");
            }
            // right
            for(int i=startRow+1; i<=endRow; i++){
                System.out.print(matrix[i][endCol] + " ");
            }
            // bottom
            for(int j=endCol-1; j>=startCol; j--){
                if(startRow == endRow){
                    break;
                }
                System.out.print(matrix[endRow][j] + " ");
            }
            // left
            for(int i=endRow-1; i>=startRow+1; i--){
                if(startCol == endCol){
                    break;
                }
                System.out.print(matrix[i][startCol] + " ");
            }

            startCol++;
            startRow++;
            endCol--;
            endRow--;
        }
    }

    public static int diagonalSumM1(int matrix[][]){ //O(n^2)
        int sum = 0;

        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[0].length; j++){
                if(i == j){
                    sum += matrix[i][j];
                }
            }
        }
        return sum;
    }

    public static int diagonalSumM2(int matrix[][]){ //O(n)
        int sum = 0; 

        for(int i=0; i<matrix.length; i++){
            // primary diagonal
            sum += matrix[i][i];
            // secondary diagonal
            if(i != matrix.length-1-i /* i.e. i != j */){
                sum += matrix[i][matrix.length-1-i];
            }
        }
        return sum;
    }

// 3-7-2023 L-152
    public static boolean staircaseSearch(int matrix[][] , int key){
        int row = 0, col = matrix[0].length-1;

        while(row < matrix.length && col >= 0){
            if(matrix[row][col] == key) {
                System.out.println("found key at (" + row + "," + col + ")");
                return true;
            }
            else if(key < matrix[row][col]){
                col--;
            }
            else{
                row++;
            }
        }
        System.out.println("key is not found!");
        return false;
    }

// -------------------------------------------------------------- Assignment Questions --------------------------------------------------------------

    public static int print7s(int matrix[][]){
        int count = 0;
        // changing the rows
        for(int i = 0; i < matrix.length; i++){
            // changing the columns
            for(int j = 0; j < matrix[0].length; j++){
                if(matrix[i][j] == 7){
                    count++;
                }
            }
        }
        System.out.print("7 has came in the matrix " + count + " times .");
        return count;
    }

// 5-7-2023
    public static void sumSecondRow(int matrix[][]){
        int sum = 0;
        for(int col = 0; col < matrix[0].length; col++){
            sum += matrix[1][col];
        }
        System.out.println(sum);
    }

    public static void Transpose(int matrix1[][]){
        int matrix2[][] = new int[3][2];
        // changing the columns
        for(int col = 0; col < matrix1[0].length; col++){
            // changing the rows
            for(int row = 0; row < matrix1.length; row++){
                matrix2[col][row] = matrix1[row][col]; 
            }
        }
        // printing the transposed matrix (matrix2)
        outputMatrix(matrix2);
    }

    public static void main(String args[]){
        int matrix[][] = {{1, 2, 3, 4},
                          {5, 6, 7, 8},
                          {9, 10, 11, 12},
                           {13, 14, 15, 16}};

        int matrix1[][] = {{1, 2, 3},
                           {4, 5, 6}};
                           
        Transpose(matrix1);
    }
}
