// Find if any pair in a Sorted ArrayList has a target sum.

import java.util.ArrayList;

public class _305_Pair_Sum_1 {
    
    public static boolean pairSum1(ArrayList<Integer> list, int target) {

        for (int i=0; i<list.size(); i++){
            for (int j=0; j<list.size(); j++){
                if(list.get(i) + list.get(j) == target) {
                    return true;
                }
            }
        }
        return false;
    }




    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        // Add elements to the list
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        int target = 5; // Declare your int variable as needed

        System.out.println(pairSum1(list, target));
    }
}

