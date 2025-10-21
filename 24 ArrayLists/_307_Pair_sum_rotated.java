// Find if any pair in a Sorted & Rotated ArrayList has a target sum.

import java.util.ArrayList;

public class _307_Pair_sum_rotated {
    
    public static boolean pairSum(ArrayList<Integer> list, int target) {

        int n = list.size();

        // finding breaking point
        int BP = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > list.get(i + 1)) {
                BP = i;
                break;
            }
        }

        int leftP = BP + 1;  // smallest
        int rightP = BP;  // largest

        while (leftP != rightP) {
            // case 1
            if (list.get(leftP) + list.get(rightP) == target) {
                return true;
            }
            // case 2
            if (list.get(leftP) + list.get(rightP) < target) {
                // using modulo arithmatic rules
                leftP = (leftP + 1) % n;
            } else {
                // case 3
                rightP = (n + rightP - 1) % n;
            }
        }
        return false;
    }


    public static void main(String args[]) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);

        int target = 16;

        System.out.println(pairSum(list, target));

    }
}
