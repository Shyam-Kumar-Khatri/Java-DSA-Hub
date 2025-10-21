public class Patterns {

    public static void hollow_rectangle(int totrows, int totcol){
        // outter loop
        for ( int i=1; i<=totrows; i++){
            // inner loop
            for ( int j=1; j<=totcol; j++){
                // cell number
                if (i==1 || i == totrows || j == 1 || j == totcol){
                    System.out.print("*");
                } else { 
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void inverted_rotated_half_pyramid(int n) {

        // outer loop
        for (int i=1; i <= n; i++){
            // spaces
            for ( int j = 1; j <= n-i; j++){
                System.out.print(" ");
            }
            // stars
            for ( int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void inverted_rotated_half_pyramid_withNumbers(int n){

        // outer 
        for(int i = 1; i <= n; i++ ){
            // inner number
            for ( int j = 1; j<=n-i+1; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void Floyds_triangle(int n) {
        int counter = 1;

        // line
        for ( int i = 1; i <= n; i++) {
            
            // inner - check the positions and print numbers
            for ( int j = 1; j <= i ; j++){
                System.out.print(counter + " ");
                counter++;
            }
            System.out.println();
        }

    }

    public static void zero_one_triangle(int n) {
        
        for ( int i=1; i<=n; i++){

            for ( int j=1; j<=i; j++){
                if ( (i+j) % 2 == 0 ){
                    System.out.print("1");
                } else { 
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }

public static void Butterfly(int n) {
    // 1st loop
    for ( int i = 1; i <= n; i++){
    //  stars = i
        for ( int j = 1; j <= i; j++){
            System.out.print("*");
        }
        
    // spaces = 2(n-i)
        for ( int j = 1; j <= 2*(n-i); j++){
        System.out.print(" ");
    }
    // stars = i
        for (int j = 1; j <= i; j++ ){
            System.out.print("*");
        }
        System.out.println();
    }
    // 2nd 
    for (int i = n; i >= 1; i--){
        //  stars = i
        for ( int j = 1; j <= i; j++){
            System.out.print("*");
        }
        
    // spaces = 2(n-i)
        for ( int j = 1; j <= 2*(n-i); j++){
        System.out.print(" ");
    }
    // stars = i
        for (int j = 1; j <= i; j++ ){
            System.out.print("*");
        }
        System.out.println();
    }
}

    public static void main(String args[]) {
        // hollow_rectangle(4, 5);
        // inverted_rotated_half_pyramid(4);
        // inverted_rotated_half_pyramid_withNumbers(5);
        // Floyds_triangle(5);
        // zero_one_triangle(5);
        Butterfly(5);
    }
}
