/*

You are given an integer array nums.

You must replace exactly one element in the array with any integer value in the range [-105, 105] (inclusive).

After performing this single replacement, determine the maximum possible product 
of any three elements at distinct indices from the modified array.

Return an integer denoting the maximum product achievable.


*/


class Solution {
    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;

        for (int num : nums){
            num = Math.abs(num);
            if (num > max1){
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }

        return (long) max1 * max2 * 100000L;       
    }
}


public class Maximum_Product_of_Three_Elements_After_One_Replacement {
    public static void main(String[] args) {
        Solution s = new Solution();
        int [] nums1 = {-5,7,0};
        int [] nums2 = {-4,-2,-1,-3};
        int [] nums3 = {0,10,0};
        int [] nums4 = {-100000,-100000,-100000};

        System.out.println("\nWant : 3500000\nWas  : " + s.maxProduct(nums1));
        System.out.println("\nWant : 1200000\nWas  : " + s.maxProduct(nums2));
        System.out.println("\nWant : 0\nWas  : " + s.maxProduct(nums3));
        System.out.println("\nWant : 1000000000000000\nWas  : " + s.maxProduct(nums4));
    }
}
