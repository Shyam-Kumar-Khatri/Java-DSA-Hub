import java.util.Scanner;



public class JavaBasics {
/* 
    public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    System.out.print("enter the number : ");
    int a = sc.nextInt();

    int sum = 0;

    while ( a != 0 ){
        sum = sum + ( a % 10 );
        a = ( a - ( a % 10 )) / 10;
    }
    System.out.println(sum);
    
}
}
*/

 
// inverted rotated half pyramid
public static void inverted_rotated_half_pyramid(int n) {
    //outer 
    for ( int i = 1 ; i <= n ; i++) {
        // spaces
        for ( int j=1; j<=n-i; j++){
            System.out.print(" ");
        }
        // stars
        for ( int j=1; j<=i; j++){
            System.out.print("*");
        }
        System.out.println();
    }
}

// to calculate the number is prime or not ( method 1)
public static void IsPrime(){
Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int f = 0 ;
        for ( int i = 1; i< n; i++) {
            if ( n % i == 0) {
                f ++;

            }
        }if ( f==1 ) {
            System.out.println( " prime");
        }else { 
            System.out.println( "not prime");
        }
    }    


    // to calculate the number is prime or not ( method 2)
public static boolean isPrime(int n) {
    boolean isPrime= true;
    for ( int i = 2; i< n; i++) {
        if ( n % i == 0) {
            isPrime= false;           
            break;
        }
        
    }
    return isPrime;
}

// isPrime (method 3)
public static boolean IsPrimeM3 (int n) {
    boolean IsPrime = true;

    for ( int i = 2; i <= Math.sqrt(n); i++){
        if ( n % i == 0 ) {
            IsPrime = false;
        }
    }

    if (IsPrime == true) {
        System.out.println("Prime");
    } 
    else {
        System.out.println("not Prime");
    }
    return IsPrime;
}

// isPrime (method 4)
public static boolean IsPrimeM4 (int n) {
    boolean IsPrime = true;

    for ( int i = 2; i <= Math.sqrt(n); i++){
        if ( n % i == 0 ) {
            IsPrime = false;
        }
    } return IsPrime;
}


//  Primes in Range
public static void PrimesInRange(int n){
    for ( int i = 2 ; i <= n ; i++ ) {
        
        if ( IsPrimeM4(i) == true ) {
            System.out.print(i + " ");
        }
    
    } System.out.println();
}


// to calculate sum
public static void calculateSum() {
    Scanner sc = new Scanner(System.in);
    int num1 = sc.nextInt();
    int num2 = sc.nextInt();
    int sum =  num1+num2;
    System.out.println(sum);
}

// to calculate multiply of two numbers , jo ki hum main function me hi enter karenge.
public static int multiply(int a , int b) {
    int product = a * b ;
    return product ;
}

// Factorial of n
public static int Factorial(int n) {
    int f = 1;
    for ( int i = 1 ; i <= n ; i ++) {
       f = f * i;
       }return f; // final f will be my factorial of n
}

public static void main(String args[]) {
    // inverted_rotated_half_pyramid(7);
    // System.out.println(isPrime(11));
    // calculateSum();
    /*int a = 5;
    int b = 3;
    int prod = multiply(a, b);
    System.out.println(prod);*/
    // System.out.println(Factorial(5));
    // IsPrimeM3(12);
    PrimesInRange(100);
    }
}


