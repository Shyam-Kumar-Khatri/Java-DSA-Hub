import java.util.*;

import javax.print.attribute.standard.NumberUpSupported;

// Linear search
public class ArrayCC {
public static int linearSearch(String manu[], String skey) {
        
        for (int i = 0; i < manu.length ; i++) {
            if (manu[i] == skey) {
                return i;
            }
        }
        return -1;
    }
    /* 
    public static void main(String args[]){
        // int numbers[] = {2,4,6,8,10,12,14,16};
        // int key = 16;
        
        String skey = "samosa";
        String manu[] = {"dosa", "chole bhature", "samosa"};

        int index = linearSearch(manu, skey);
        if(index == -1){
            System.out.println("NOT found");
        }
        else{
            System.out.println("key is at index : "+ index);
        }
        
    }
}
*/


// finding largest in the array
public static int getLargest(int numbers[]){
        int largest = Integer.MIN_VALUE;

        for ( int i = 0; i < numbers.length; i++){
            if( largest < numbers[i]){
                largest = numbers[i];
            }
        }
        return largest;
    }
/* 
    public static void main(String args[]){
        int numbers[] = {1,2,6,3,5};
        System.out.println("largest value is : " + getLargest(numbers));
    }
}
*/

// Binary Search
public static int binarySearch(int numbers[], int key) {
        int start = 0, end = numbers.length-1;

        while ( start <= end ){
            int mid = (start + end)/2;

            // comparisons
            if(numbers[mid] == key ){
                return mid;
            }
            if(numbers[mid] < key ){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return -1;
    }

// Reverse of an Array
public static void reverse ( int numbers[]){
            int first = 0, last = numbers.length-1;

            while( first < last ){
                // swap
                int temp = numbers[last];
                numbers[last] = numbers[first];
                numbers[first] = temp;

                first++;
                last--;
            }
        }

public static void printPairs(int numbers[]){
            for(int i = 0; i<numbers.length; i++) {
                int curr = numbers[i];
                for(int j = i+1; j<numbers.length; j++) {
                    System.out.print("(" + curr + "," + numbers[j] + ") ");
                }
                System.out.println();
            }
        }

public static void printSubarrays(int numbers[]) {
            int ts = 0;
            for ( int i = 0; i<numbers.length ; i++){
                int start = i;
                for(int j = i; j<numbers.length; j++) {
                    int end = j;
                    for ( int k = start; k<=end; k++) {
                        System.out.print(numbers[k] + " ");
                    }
                    ts++;
                    System.out.println();
                }
                System.out.println();
            }

            System.out.println("total subarrays are: " + ts);
        }

public static void maxSubarraySum(int numbers[]){
            int currSum = 0;
            int maxSum = Integer.MIN_VALUE;

            for ( int i = 0; i<numbers.length ; i++){
                int start = i;
                for(int j = i; j<numbers.length; j++) {
                    int end = j;
                    currSum = 0;
                    for ( int k = start; k<=end; k++) {
                        currSum += numbers[k];
                    }
                    System.out.println(currSum);
                    if(maxSum < currSum){
                        maxSum = currSum;
                    }
                }
                
            }

            System.out.println("max sum = " + maxSum);
        }

// prefix sum
public static void maxSubarraySum2 (int numbers2[]) {
            int currSum = 0;
            int maxSum = Integer.MIN_VALUE;
            int prefix[] = new int[numbers2.length];

            prefix[0] = numbers2[0];

            // calculate prefix array
            for(int i=1; i<prefix.length; i++){
                prefix[i] = prefix[i-1] + numbers2[i];
            }

            for(int i = 0; i<numbers2.length; i++){
                int start = i;
                for(int j=1; j<numbers2.length; j++){
                    int end = j;

                    currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];

                    if(maxSum < currSum){
                        maxSum = currSum;
                    }
                }
            }
            System.out.println("max sum = " + maxSum);
        }

public static void kadanes(int numbers3[]){
            int ms = Integer.MIN_VALUE; // max sum
            int cs = 0;

            for(int i=0; i < numbers3.length; i++){
                cs = cs + numbers3[i];
                if(cs<0){
                    cs=0;
                }
                ms = Math.max(cs,ms);
            }
            
            System.out.println("our max subarray sum is : " + ms);
        }

public static int trappedRainwater(int height[]){
        int n = height.length;
        // calculate left max boundary - array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i=1; i<n; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }

        // calculate right max boundary - array
        int rightMax[] = new int[n];
        rightMax[n-1] = height[n-1];
        for(int i=n-2; i>=0; i--) {
            rightMax[i] = Math.max(height[i],  rightMax[i+1]);
        }

        int trappedWater = 0;
        // loop
        for(int i=0; i<n; i++){
        // waterLevel = min(leftmax bound, rightmax bound)
        int waterLevel = Math.min(leftMax[i], rightMax[i]);
        // trapped water = waterLevel - height[i]
        trappedWater += waterLevel - height[i];
        }

        return trappedWater;
    }

public static int buyAndSellStocks(int prices[]) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i=0; i<prices.length; i++) {
            if(buyPrice < prices[i]) {
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = prices[i];
            }
        }

        return maxProfit;
    }

    // ---------------------------------- Assignment Problems -------------------------------------

// QUES(1) :- to check any number has repeated in the array or not
public static boolean numRepeat(int array[]){
    
    // element to be get checked
    for(int i=0; i<array.length; i++){

        // all the rest elements of the array with which we compare the numbers we get in first loop
        for(int j=i+1; j<array.length; j++){
            if(array[i] == array[j]){
                return true;
            }
        }
    }
    return false;
}

// QUES(2):- 
public static int ArrRotateSearch(int array[]){

    Scanner sc = new Scanner(System.in);
    int rotated_Array[] = new int[array.length];
    int k;
    System.out.println("enter the index about which you want to rotate the array :-");
    k = sc.nextInt();
    int j = k;
    // creating a new rotated array about any index
    for(int i=0 /*, j=k */; i<(array.length - k)/* , j<array.length */; i++/* , j++*/){
        rotated_Array[i] = array[j];
        j++;
    }
    int l=0;
    for(int i=(array.length-k); i<(array.length); i++){
        rotated_Array[i] = array[l];
        l++;
    }

    // printing the rotated array
    System.out.println("the rotated array about index " + k + " is :- ");
    for(int i=0; i<array.length; i++){
        System.out.print( rotated_Array[i] + " ");
    }
    System.out.println();
    System.out.println("enter the target you want to search in the rotated array and print its index :- ");
    int target = sc.nextInt();

    // min will have index of minimum element of rotated_Array
    int min = minSearch(rotated_Array);
    System.out.println("the min value index in rotated array is : " + min );
    
    if( rotated_Array[min] == target ){
        System.out.print("the index of the entered target in the array is " + min);
        return 0;
    }
    if( rotated_Array[rotated_Array.length - 1] < target ){
        return searchLeft(rotated_Array, target);
    }
    else{
        return searchRight(rotated_Array, target);
    }
    
}

public static int minSearch(int array[]){
    int minIndex=0;
    int min = array[0];
    for(int i=0; i<array.length; i++){
        if(min > array[i]){
            min = array[i];
            minIndex = i;
        }
    }
    return(minIndex);
}

public static int searchLeft(int array[], int target){
    int start = 0;
    int end = minSearch(array);

    while( start <= end ){
        int mid = (start + end)/2;

        // comparison
        if( array[mid] == target ){
            System.out.print("value of the index in rotated array where the entered target is prensent is :- " + mid);
            break;
        }
        if( array[mid] < target ){
            start = mid + 1;
        }
        else{
            end = mid - 1;
        }
        System.out.print("-1");
    }
    
    return 0;
}

public static int searchRight(int array[], int target){
    int start = minSearch(array);
    int end = array.length - 1;

    while( start <= end ){
        int mid = (start + end)/2;
        
        // comparison
        if( array[mid] == target ){
            System.out.print("value of the index in rotated array where the entered target is prensent is :- " + mid);
            break;
        }
        if( array[mid] < target ){
            start = mid + 1;
        }
        else{
            end = mid - 1;
        }
        System.out.print("-1");
    }
    
    return 0;
}

public static int sale_Profit(int array[]){
    
    int minPrice = array[0];
    int minPriceDay = 0;

    // searching for min price to buy and its day number
    for(int i=0; i<array.length; i++){
        if( minPrice > array[i] ){
            minPrice = array[i];
            minPriceDay = i+1;
        }
    }
    
    // searching for price to sell after the day we have made out transection
    int maxSellPrice = minPrice;
    for(int j=minPriceDay; j<array.length; j++ ){
        if(maxSellPrice < array[j] ){
            maxSellPrice = array[j];
        }
    }
    if( maxSellPrice > minPrice ){
        return ( maxSellPrice - minPrice );
    }
    else{
        return 0;
    }
}


public static void main(String args[]){
        int numbers[] = {2,4,6,8,10,12,14};
        int numbers2[] = {-1,-2,6,-1,-2};
        int numbers3[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        int prices[] = {7, 1, 5, 3, 6, 4};
        
        // int key = 10;

        // System.out.println("index for key is : " + binarySearch(numbers, key));

        // reverse(numbers);

        // print
        // for(int i = 0; i<numbers.length; i++){
        //     System.out.print(numbers[i] + " ");
        // }
        // System.out.println();

        // printPairs(numbers);

        // printSubarrays(numbers);

        // maxSubarraySum(numbers);

        // maxSubarraySum2(numbers2);

        // kadanes(numbers3);

        // System.out.println(trappedRainwater(height));

        // System.out.println(buyAndSellStocks(prices));

        // System.out.print(numRepeat(height));

        // ArrRotateSearch(numbers);

        System.out.print(sale_Profit(numbers));
    }
}