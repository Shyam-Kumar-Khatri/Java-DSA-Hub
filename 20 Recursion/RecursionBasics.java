public class RecursionBasics {

    // print n natural numbers in decreasing order
    public static void printDec(int n){
        if(n == 1){
            System.out.print(n);
            return;
        }
        System.out.print(n+" ");
        printDec(n-1); //* recursion is applied after print statement
    } // * time complexity is O(n) and space complexity is O(n)

    // print n natural numbers in increasing order
    public static void printInc(int n){
        if(n == 1){
            System.out.print(n+" ");
            return;
        }
        printInc(n-1); //* recursion is applied before print statement
        System.out.print(n+" ");
    } // * time complexity is O(n) and space complexity is O(n)
 
    // function to calculate the factorial of n 
    public static int fact(int n){
        if(n == 0){
            return 1;
        }
        int fn = n * fact(n-1);
        return fn;
    } // * time complexity is O(n) and space complexity is O(n)

    // function to calculate the sum n natural numbers
    public static int calcSum(int n){
        if(n == 1){
            return 1;
        }
        int Snm1 = calcSum(n-1);
        int Sn = n + Snm1;
        return Sn;
    } // * time complexity is O(n) and space complexity is O(n)

    // function to calculate the nth fibonacci number
    public static int fib(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        int fnm1 = fib(n-1);
        int fnm2 = fib(n-2);
        int fn = fnm1 + fnm2; //* double recorsion is called
        return fn;
    } // * time complexity is O(n) and space complexity is O(2^n)

    // check if array is sorted or not
    public static boolean isSorted(int arr[], int i){
        if(i == arr.length-1){
            return true;
        }
        if(arr[i] > arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    } // * time complexity is O(n) and space complexity is O(n)

    // give the index of the key when it occur first time in the array
    public static int firstOccurence(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }
        return firstOccurence(arr, key, i+1);
    }

    // todo :- last occurence nikalne ke ke ye dono methods filhal samajh ni aaye hain mujhe ye baad me dekhunga ya inka koi or solution dhundna hoga
    // give the index of the key when it occur last time in the array
    public static int lastOccurenceM1(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        int isFound = lastOccurenceM1(arr, key, i+1);
        if(isFound == -1 && arr[i] == key){
            return i;
        }
        return isFound;
    }

    public static int lastOccurenceM2(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        int isFound = lastOccurenceM2(arr, key, i+1);
        if(isFound != -1){
            return isFound;
        }
        // check with self
        if(arr[i] == key){
            return i;
        }
        return isFound;
    }

    // Print x to the power n
    public static int powerM1(int x, int n){
        if(n == 0){
            return 1;
        }
        int xnm1 = powerM1(x, n-1);
        int xn = x * xnm1;
        return xn;
    } // * time complexity is O(n) and space complexity is O(n)

    public static int powerM2(int x, int n){ // this is an optimized way to calculate the power of a number
        if(n == 0){
            return 1;
        }
        int halfPower = powerM2(x, n/2);
        int halfPowerSqr = halfPower * halfPower;

        // n is odd
        if(n % 2 != 0){
            halfPowerSqr = x * halfPowerSqr;
        }
        return halfPowerSqr;
    } // * time complexity is O(logn) and space complexity is O(logn)

    // ***
    // tiling problem (asked in Amazon)
    public static int tilingProblem(int n) { // 2 x n (floor size)
        // base case
        if(n == 0 || n == 1){
            return 1;
        }

        // kaam
        // vertical choice
        int fnm1 = tilingProblem(n-1);

        // horizontal choice
        int fnm2 = tilingProblem(n-2);

        int totways = fnm1 + fnm2;
        return totways;
    }

    // ***
    // Remove Duplicates in a String
    public static void removeDuplicates(String str, int index, StringBuilder newStr, boolean map[]){
        if(index == str.length()) {
            System.out.println(newStr);
            return;
        }
        // kaam
        char currChar = str.charAt(index);
        if(map[currChar - 'a'] == true){
            // i.e. currChar is duplicate
            removeDuplicates(str, index + 1, newStr, map);
        } else {
            map[currChar - 'a'] = true;
            removeDuplicates(str, index + 1, newStr.append(currChar), map);
        }
    }

    // ***
    // Friends Pairing Problem
    public static int friendsPairing(int n){
        if(n == 1 || n == 2){
            return n;
        }

        // choice
        // single
        int fnm1 = friendsPairing(n-1);
        
        // pair
        int fnm2 = friendsPairing(n-2);
        int pairWays = (n-1) * fnm2;

        // totWays
        int totWays = fnm1 + pairWays;
        return totWays;
    }

    // ***
    // Print Binary Strings
    public static void printBinStrings(int n, int lastPlace, String str){
        // base case
        if(n == 0){
            System.out.println(str);
            return;
        }

        // kaam
        printBinStrings(n-1, 0, str + "0");

        if(lastPlace == 0){
            printBinStrings(n-1, 1, str + "1");
        }
    }

    // -----------------------------------------Assignment Questions--------------------------------
    //* Ques 1 :-
    public static void printAllOccurrences(int arr[], int key, int index){
        // base case
        if(index == arr.length){
            return;
        }

        // kaam
        if(arr[index] == key){
            System.out.print(index);
        }
        printAllOccurrences(arr, key, index+1);
        return;
    }

    // * Ques 2 :-
    public static void numberToString(int number){
        String digits[] = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};
        // base case
        if(number == 0){
            return;
        }

        // kaam
        numberToString(number/10);
        int n = number % 10;
        System.out.print(digits[n] + " ");
        return;
    }

    // * Ques 3 :-
    // ye solution agar samajh na aaye to net pe thoda sa search kerna iske baare me
    public static int length(String str){
        // base case
        if(str.length() == 0) {
            return 0;
        }
        return length(str.substring(1)) + 1;
    }

    // * Ques 4 :-
    // * Solution 1 :-
    public static void numberOfSubstrings(String str, int index, int counts1){
        int m; // index which will come after the index we are checking
        int count = 0;
        StringBuilder counts = new StringBuilder();
       {    // base case
            if(index == str.length()){
                return;
            }
            // kaam
            char a = str.charAt(index);
            System.out.println(str.charAt(index));
            
            // count ++;
            for(m = index+1; m <= str.length()-1; m++){
                if(a == str.charAt(m)){
                    System.out.println(str.substring(index, m+1));
                    counts1 ++;
                    counts.append(count);
                }
            }
            numberOfSubstrings(str, index+1, counts1++);
        }
        // return (str.length() + counts.length());
        // System.out.println(count);
        // return str.length() + counts1;
    }

    // * Solution 2 :-
    static boolean checkEquality(String s)
	{
		return (s.charAt(0) == s.charAt(s.length() - 1));
	}
	
	static int countSubstringWithEqualEnds(String s)
	{
		int result = 0;
		int n = s.length();
	
		// Starting point of substring
		for (int i = 0; i < n; i++)
	
		// Length of substring
		for (int len = 1; len <= n-i; len++)
	
			// Check if current substring has same
			// starting and ending characters.
			if (checkEquality(s.substring(i, i + len)))
				result++;
	
		return result;
	}

    // **** Ques 5 :-
    public static void towerOfHanoi(int n, String src, String helper, String dest) {
        if(n == 1) {
            System.out.println("transfer disk " + n + " from " + src + " to " + dest);
            return;
        }
        //transfer top n-1 from src to helper using dest as 'helper'
        towerOfHanoi(n-1, src, dest, helper);

        //transfer nth from src to dest
        System.out.println("transfer disk " + n + " from " + src + " to " + helper);

        //transfer n-1 from helper to dest using src as 'helper'
        towerOfHanoi(n-1, helper, src, dest);
    }



    public static void main(String args[]){
        int n = 4;
        towerOfHanoi(n, "A", "B", "C");
    }
}
