import java.util.Arrays;
import java.util.HashMap;

/*

You are given a 0-indexed array nums that consists of n distinct positive integers. 
Apply "m" operations to this array, where in the ith operation you replace the number operations[i][0] with operations[i][1].

It is guaranteed that in the ith operation:

-   operations[i][0] exists in nums.

-   operations[i][1] does not exist in nums.

Return the array obtained after applying all the operations.

*/

class SolutionReplace_Elements_in_an_Array {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> numToIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) numToIndex.put(nums[i], i);

        for (int j = 0; j < operations.length; j++){
            int oldval = operations[j][0];
            int newval = operations[j][1];

            int i = numToIndex.remove(oldval);
            nums[i] = newval;
            numToIndex.put(newval, i);


        }

        return nums;        
    }
}

public class Replace_Elements_in_an_Array {
    public static void main(String[] args) {
        int [] nums1 = {1,2,4,6};
        int [] nums2 = {1,2};

        int [][] operations1 = {{1, 3}, {4, 7}, {6, 1}};
        int [][] operations2 = {{1, 3}, {2, 1}, {3, 2}};
    
        SolutionReplace_Elements_in_an_Array s = new SolutionReplace_Elements_in_an_Array();
        System.out.println("\nWant : [3, 2, 7, 1]\nWas  : " + Arrays.toString(s.arrayChange(nums1, operations1)));
        System.out.println("\nWant : [2, 1]\nWas  : " + Arrays.toString(s.arrayChange(nums2, operations2)));
    
    }
}
