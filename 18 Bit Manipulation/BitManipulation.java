

public class BitManipulation {
    
// 27-7-2023 L-171 to L-179
// * basic bit manipulation introduction written in my notebook/copy

// 28-7-2023 L-180
    public static void OddOrEven(int n){
        int bitmask = 1; 
        // * yahan per 1 ko hum log Bitmask kahenge
        if((n & bitmask) == 0){
            // even numbet
            System.out.println("even number");
        } else {
            System.out.println("odd number");
        }
    }

// 4-8-2023 L-181
    public static int getIthBit(int n, int i){
        int bitMask = 1<<i;
        if((n & bitMask) == 0){
            return 0;
        } else{
            return 1;
        }
    } 
    
// L-182
    public static int setIthBit(int n, int i){ // yahan per hum Ith bit ko 1 ke equal karenge
        int bitMask = 1<<i;
        return n | bitMask;
    }

// L-183
    public static int clearIthBit(int n, int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }

// L-184
    public static int updateIthBit(int n, int i, int newBit){
        // ! M - 1
        // if(newBit == 0){
        //     return clearIthBit(n, i);
        // } else {
        //     return setIthBit(n, i);
        // }
        
        // ! M - 2
        n = clearIthBit(n, i);
        int BitMask = newBit<<i;
        return n | BitMask;
    }

// L-185
    public static int clearIBits(int n, int i){
        int bitMask = (~0)<<i;
        return n & bitMask;
    }

// 6-8-2023 L-186
    public static int clearBitsinRange(int n, int i, int j){
        int a = ((~0)<<(j+1));
        int b = (1<<i)-1;
        int bitMask = a | b;
        return n & bitMask;
    }

// 7-8-2023 L-187
    public static boolean isPowerOfTwo(int n){
        return (n&(n-1)) == 0;
    }

// L-188
    public static int countSetBits(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) != 0){ // check our LSB
                count++;
            }
            n = n>>1;
        }
        return count;
    }

//8-8-2023 L-189
    public static int fastExpo(int a, int n){
        int ans = 1;

        while (n > 0){
            if((n & 1) != 0){ // check LSB
                ans = ans * a;
            }
            a = a * a;
            n = n >> 1;
        }
        return ans;
    }

// ------------------------------------------Assignment Questions------------------------------------
// Ques 2 :-
// *
    public static void swapWithoutThirdVariable(int a, int b){
        // swap using xor
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After swap: a=" + a + "and b=" + b);
    }

// Ques 3 :-
// *
    public static void addOneByBitManipulation(){
        int x = 6;
        System.out.println(x + " + " + 1 + " is " + -~x);
        x = -4;
        System.out.println(x + " + " + 1 + " is " + -~x);
        x = 0;
        System.out.println(x + " + " + 1 + " is " + -~x);
    }

// Ques 4 :-
// *
    public static void uppercaseToLowecase(){
        // Convert uppercase character to lowercase
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            System.out.print((char)(ch | ' '));
            // prints abcdefghijklmnopqrstuvwxyz
            }
    
    }

// Ques 5 :-
/*
    * A Good read of hacks using bits (you can check this out in your free time) :
    http://graphics.stanford.edu/~seander/bithacks.html
*/

    public static void main(String args[]){
        uppercaseToLowecase();
    }
}
