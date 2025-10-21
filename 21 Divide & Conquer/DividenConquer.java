

public class DividenConquer {
    
    public static void printArr(int arr[]){
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    
    // * Merge Sort
    public static void mergeSort(int arr[], int si, int ei){
        // base case
        if(si >= ei){
            return;
        }
        // kaam
        int mid = si + (ei - si)/2; //i.e. (si+ei)/2
        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, ei);

        merge(arr, si, mid, ei);
    } //* time complexity of Merge Sort is O(nlogn) and space complexity is O(n)

    public static void merge(int arr[], int si, int mid, int ei){
        int temp[] = new int[ei-si+1];
        int i = si; //index for 1st sorted part
        int j = mid+1; //index for 2nd sorted part
        int k = 0; //index for temp

        while( i <= mid && j <= ei){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        // for leftover elements of 1st sorted part
        while(i <= mid){
            temp[k++] = arr[i++];
        }

        // for leftover elements of 2nd sorted part
        while(j <= ei){
            temp[k++] = arr[j++];
        }

        // copy temp to original array
        for(k = 0, i = si; k < temp.length; k++, i++){
            arr[i] = temp[k];
        }
    }

    // * Quick Sort
    public static void quickSort(int arr[], int si, int ei){
        // Base Case
        if(si >= ei){
            return;
        }
        // last element or Pivot element
        int pIdx = partition(arr, si, ei);
        quickSort(arr, si, pIdx-1); //left
        quickSort(arr, pIdx+1, ei); //right
    }

    public static int partition(int arr[], int si, int ei){
        int pivot = arr[ei];
        int i = si-1; //to make place for elements smaller than pivot
        
        for(int j=si; j<ei; j++){
            if(arr[j] <= pivot){
                i++;
                // swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        int temp = pivot;
        arr[ei] = arr[i]; //* pivot = arr[i] (yahan pe ye nahi likhna kyuki humko call by reference kerna hai)
        arr[i] = temp;
        return i;
    }

    // * Search in Rotated Sorted Array
    public static int search(int arr[], int tar, int si, int ei){
        // Base case
        if(si > ei){
            return -1;
        }
        // Kaam
        int mid = si + (ei-si)/2;

        // case FOUND
        if(arr[mid] == tar){
            return mid;
        }

        // mid on L1
        if(arr[si] <= arr[mid]){
            // case a : left
            if(arr[si] <= tar && tar <= arr[mid]){
                return search(arr, tar, si, mid-1);
            } else {
                // case b : right
                return search(arr, tar, mid+1, ei);
            }
        }

        // mid on L2
        else {
            // case c : right
            if(arr[mid] <= tar && tar <= arr[ei]){
                return search(arr, tar, mid+1, ei);
            } else {
                // case d : left
                return search(arr, tar, si, mid-1);
            }
        }
    }

// ---------------------------------Assignment Question------------------------------------
    // * Ques 1 :- Apply Merge sort to sort an array of Strings
    // * Solution :- by me (wrong)

    // Return true if str1 appears before str2 in alphabetical order
    public static boolean isAlphabeticallySmaller(String str1, String str2){
        if(str1.compareTo(str2) < 0) {
            return true;
        }
        return false;
    }

    public static String[] merge(String[] arr1, String[] arr2){
        int m = arr1.length;
        int n = arr2.length;
        String[] arr3 = new String[m + n];

        int idx = 0;

        int i = 0;
        int j = 0;

        while ( i < m && j < n){
            if (isAlphabeticallySmaller(arr1[i], arr2[j])) {
                arr3[idx] = arr2[i];
                i++;
                idx++;
            } 
            else {
                arr3[idx] = arr2[j];
                j++;
                idx++;
            }
        }
        while (i < m){
            arr3[idx] = arr1[i];
            i++;
            idx++;
        }
        while(j < n){
            arr3[idx] = arr1[j];
            j++;
            idx++;
        }
        return arr3;
    }

    // function to mergeSort 2 arrays
    public static String[] mergeSortStrings(String[] arr, int si, int ei){
        if(si == ei){
            String[] A = {arr[si]};
            return A;
        }
        int mid = si + (ei - si) / 2;
        String[] arr1 = mergeSortStrings(arr, si, mid);
        String[] arr2 = mergeSortStrings(arr, mid+1, ei);

        String[] arr3 = merge(arr1, arr2);
        return arr3;
    }

    // * Solution :- by Apna College (right)
    //function to mergeSort 2 arrays
    public static String[] mergeSort2(String[] arr, int lo, int hi) {
        if (lo == hi) {
            String[] A = { arr[lo] };
            return A;
        }

        int mid = lo + (hi - lo) / 2;

        String[] arr1 = mergeSort2(arr, lo, mid);
        String[] arr2 = mergeSort2(arr, mid + 1, hi);
        String[] arr3 = merge2(arr1, arr2);

        return arr3;
    }
    
    static String[] merge2(String[] arr1, String[] arr2) {
        int m = arr1.length;
        int n = arr2.length;
        String[] arr3 = new String[m + n];
        int idx = 0;
        int i = 0;
        int j = 0;
        while (i < m && j < n) {
            if (isAlphabeticallySmaller2(arr1[i], arr2[j])) {
                arr3[idx] = arr1[i];
                i++;
                idx++;
            }
            else {
                arr3[idx] = arr2[j];
                j++;
                idx++;
            }
        }
        while (i < m) {
            arr3[idx] = arr1[i];
            i++;
            idx++;
        }
        while (j < n) {
            arr3[idx] = arr2[j];
            j++;
            idx++;
        }
        return arr3;
    }
        
    // Return true if str1 appears before str2 in alphabetical order
    static boolean isAlphabeticallySmaller2(String str1, String str2) {
            if (str1.compareTo(str2) < 0) {
                return true;
            }
            return false;
        }

    // ** Ques 2 :- Given an array nums of size n, return the majority element.
    /* The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array */
    // * Method 1 :- Brute force approach [Time complexity - O(n^2)]
    public static int majorityElement(int nums[]){
        int majorityCount = nums.length/2;

        for (int i=0; i<nums.length; i++) {
            int count = 0;
            for (int j=0; j<nums.length; j++) {
                if (nums[j] == nums[i]) {
                    count += 1;
                }
            }
            if (count > majorityCount) {
                return nums[i];
            }
        }
        return -1;
    } 
    
    // * Method 2 :- Divide & Conquer [Time complexity - O(n*logn)]
    public static int countInRange(int[] nums, int num, int lo, int hi) {
        int count = 0;
        for (int i = lo; i <= hi; i++) {
            if (nums[i] == num) {
                count++;
            }
        }
        return count;
    }

    private static int majorityElementRec(int[] nums, int lo, int hi) {
        // base case; the only element in an array of size 1 is the majority element.
        if (lo == hi) {
            return nums[lo];
        }

        // recurse on left and right halves of this slice.
        int mid = (hi-lo)/2 + lo;
        int left = majorityElementRec(nums, lo, mid);
        int right = majorityElementRec(nums, mid+1, hi);

        // if the two halves agree on the majority element, return it.
        if (left == right) {
            return left;
        }

        // otherwise, count each element and return the "winner".
        int leftCount = countInRange(nums, left, lo, hi);
        int rightCount = countInRange(nums, right, lo, hi);
        return leftCount > rightCount ? left : right;
    }

    public static int majorityElement2(int[] nums) {
        return majorityElementRec(nums, 0, nums.length-1);
    }
        
    // *** Ques 3 :- Find the Inversion Count in the array
    // * Method 1 :- Brute force approach [Time complexity - O(n^2)]
    public static int getInvCount(int arr[]) {
        int n = arr.length;
        int invCount = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    invCount++;
                }
            }
        }
        return invCount;
    }
        
    // * Method 2 :-  Modified Merge Sort [Time complexity - O(n* logn)]
    public static int merge2(int arr[], int left, int mid, int right) {
        int i = left, j = mid, k = 0;
        int invCount = 0;
        int temp[] = new int[(right - left + 1)];
        while ((i < mid) && (j <= right)) {
            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                k++;
                i++;
            }
            else {
                temp[k] = arr[j];
                invCount += (mid - i);
                k++;
                j++;
            }
        }
        while (i < mid) {
            temp[k] = arr[i];
            k++;
            i++;
        }
        while (j <= right) {
            temp[k] = arr[j];
            k++;
            j++;
        }
        for (i = left, k = 0; i <= right; i++, k++) {
            arr[i] = temp[k];
        }
        
        return invCount;
    }

    private static int mergeSort2(int arr[], int left, int right) {
        int invCount = 0;
        if (right > left) {
            int mid = (right + left) / 2;
            invCount = mergeSort2(arr, left, mid);
            invCount += mergeSort2(arr, mid + 1, right);
            invCount += merge2(arr, left, mid + 1, right);
        }
        return invCount;
    }

    public static int getInversions(int arr[]) {
        int n = arr.length;
        return mergeSort2(arr, 0, n - 1);
    }




    public static void main(String args[]){
        int arr[] = {1, 20, 6, 4, 5};
        System.out.println("Inversion Count = "+ getInvCount(arr));
    }
}
