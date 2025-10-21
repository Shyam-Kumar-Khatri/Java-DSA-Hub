public class Sorting_Algorithms {
    
public static void bubbleSort(int arr[]){
    for(int turn=0; turn<=arr.length-2; turn++){
        for(int j=0; j<=arr.length-2-turn; j++){
            if(arr[j] > arr[j+1]){
                // swap
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
            }
        }
    }
}

public static void printArray(int arr[]){
    for(int i=0; i<arr.length; i++){
        System.out.print(arr[i] + " ");
    }
    System.out.println();
}

public static void selectionSort(int arr[]){
    for(int i=0; i<=arr.length-2; i++){
        int minPos = i;
        for(int j=i+1; j<=arr.length-1; j++){
            if(arr[minPos] > arr[j]){
                minPos = j;
            }
        }
        // swap
        int temp = arr[minPos];
        arr[minPos] = arr[i];
        arr[i] = temp;
    }
}

public static void insertionSort (int arr[]){
    for(int i=1; i<arr.length; i++){
        int curr = arr[i];
        int prev = i-1;
        // finding out the correct pos to insert
        while(prev >= 0 && arr[prev] > curr){
            arr[prev+1] = arr[prev];
            prev--;
        }
        // insertion
        arr[prev+1] = curr;
    }
}

public static void countingSort(int arr[]){
    
    // finding the largest in the given array
    int largest = Integer.MIN_VALUE;
    for(int i=0; i<arr.length; i++){
        largest = Math.max(largest, arr[i]);
    }

    // counting the frequencies of numbers of the array and storing them in a new array count at the index same as the number
    int count[] = new int[largest+1];
    for(int i=0; i<arr.length; i++){
        count[arr[i]]++;
    }

    // sorting
    int j=0;
    for(int i=0; i<count.length; i++){
        while(count[i] > 0){
            arr[j] = i;
            j++;
            count[i]--;
        }
    }
}

// ------------------------------------------------------- Assignment Questions -------------------------------------------------

public static void bubbleSortPractice(int array[]){
	for(int turn=0; turn<array.length-2; turn++){
		for(int j=0; j<=array.length-2-turn; j++){
			if(array[j] < array[j+1]){
				// swap
				int temp = array[j];
				array[j] = array[j+1];
				array[j+1] = temp; 
			}
		}
	}
}

public static void selectionSortPractice(int array[]){
    for(int i=0; i<=array.length-2; i++){
        int minpos = i;
        for(int j=i+1; j<=array.length-1; j++){
            if(array[minpos] < array[j]){
                minpos = j;
            }
        }
        // swap
        int temp = array[minpos];
        array[minpos] = array[i];
        array[i] = temp;
    }
}

public static void insertionSortPractice(int array[]){
    for(int i=1; i<array.length; i++){
        int curr = array[i];
        int prev = i-1;
        // finding out the correct pos to insert
        while(prev >= 0 && array[prev] < curr){
            array[prev+1] = array[prev];
            prev--;
        }
        // insertion
        array[prev+1] = curr;
    }
}

public static void countingSortPractice(int array[]){
    
    // finding the largest in the given array
    int largest = Integer.MIN_VALUE;
    for(int i=0; i<array.length; i++){
        largest = Math.max(largest, array[i]);
    }

    // counting the frequencies of number of the array and storing them in a new array count at the index same as the number
    int count[] = new int[largest+1];
    for(int i=0; i<array.length; i++) {
        count[array[i]]++;
    }

    // sorting
    int j=array.length-1;
    for(int i=0; i<count.length; i++){
        while(count[i] > 0){
            array[j] = i;
            j--;
            count[i]--;
        }
    }
}

public static void main(String args[]){
    int arr[] = {3, 6, 2, 1, 8, 7, 4, 5, 3, 1};

    bubbleSortPractice(arr);
    printArray(arr);
    selectionSortPractice(arr);
    printArray(arr);
    insertionSortPractice(arr);
    printArray(arr);
    countingSortPractice(arr);
    printArray(arr);
    
}
}
