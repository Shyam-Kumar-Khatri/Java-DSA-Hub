public class MatricesPractice {
    
    public static boolean staircaseSearch(int matrix[][] , int key) {
        int col = 0 , row = matrix.length - 1;

        while(row >= 0 && col < matrix[0].length - 1){
            if(key == matrix[row][col]){
                System.out.println("found key at (" + row + "," + col + ")");
                return true;
            }
            else if(key < matrix[row][col]){
                row--;
            }
            else{
                col++;
            }
        }
        System.out.println("key is not found!");
        return false;
    }

    public static void main(String args[]){
        int matrix[][] = {{10, 20, 30, 40},
                          {15, 25, 35, 45},
                          {27, 29, 37, 48},
                          {32, 33, 39, 50}};
        
        int key = 33;                          
        staircaseSearch(matrix, key);
    }
}
