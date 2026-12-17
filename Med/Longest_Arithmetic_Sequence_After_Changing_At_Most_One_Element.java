
/*

You are given an integer array nums.

A subarray is arithmetic if the difference between consecutive elements in the subarray is constant.

You can replace at most one element in nums with any integer. Then, you select an arithmetic subarray from nums.

Return an integer denoting the maximum length of the arithmetic subarray you can select.


*/

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n < 3) return n;

        int [] take     = {2, nums[0] - nums[1]};
        int [] prevTake = {1, 0};
        int [] skip     = {2, nums[0] - nums[1]};
        int [] bride    = {0, 0};
        
        int    ans      = 3; 

        for (int i = 2; i < n; i++){
            int diff = nums[i - 1] - nums[i];
            int len  = 3;

            if (skip[1]  == diff) len = Math.max(len, skip[0] + 1);
            if (bride[1] == diff) len = Math.max(len, bride[0] + 1);
            skip  = new int[]{len, diff};
            bride = new int[]{0, 0};

            int gap = nums[i - 2] - nums[i];
            if (gap % 2 == 0){
                boolean leftFits = prevTake[0] >= 2 && prevTake[1] == gap / 2;
                bride            = new int[] {leftFits ? prevTake[0] + 2 : 3, gap / 2};
            }
            ans         = Math.max(ans, Math.max(take[0] + 1, Math.max(skip[0], bride[0])));
            prevTake    = take;
            take        = new int[] {take[1] == diff ? take[0] + 1 : 2, diff};
        }

        return ans;
    }
}

public class Longest_Arithmetic_Sequence_After_Changing_At_Most_One_Element{
    public static void main(String[] args) {
        Solution s = new Solution();


        int [] nums1 = {9,7,5,10,1};
        int [] nums2 = {1,2,6,7};

        System.out.println("\nWant : 5\nWas  : " + s.longestArithmetic(nums1));
        System.out.println("\nWant : 3\nWas  : " + s.longestArithmetic(nums2));

    }
}