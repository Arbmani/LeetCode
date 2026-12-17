/*

You are given an integer array nums.

You are allowed to replace at most one element in the array with any other integer value of your choice.

Return the length of the longest non-decreasing subarray that can be obtained after performing at most one replacement.

An array is said to be non-decreasing if each element is greater than or equal to its previous one (if it exists).


*/


class SolutionLongest_Non_Decreasing_Subarray_After_Replacing_at_Most_One_Element {
    public int longestSubarray(int[] nums) {
        int take = 1, prevTake = 1;
        int skip = 1, ans      = 1;

        
        for (int i = 1; i < nums.length; i++){
            skip     = nums[i - 1] <= nums[i] ? skip + 1 : 2;
            if (i >= 2 && nums[i - 2] <= nums[i]) skip = Math.max(skip, prevTake + 2);
            ans      = Math.max(ans, Math.max(skip, take + 1));
            prevTake = take;
            take     = nums[i - 1] <= nums[i] ? take + 1 : 1;
        }


        return ans;
    }
}



public class Longest_Non_Decreasing_Subarray_After_Replacing_at_Most_One_Element{
    public static void main(String[] args) {
        SolutionLongest_Non_Decreasing_Subarray_After_Replacing_at_Most_One_Element s = new SolutionLongest_Non_Decreasing_Subarray_After_Replacing_at_Most_One_Element();
        
        int[] nums1 = {1,2,3,1,2};
        int[] nums2 = {2,2,2,2,2};

        int[] nums3 = {7, 8};
        int[] nums4 = {8, -8};

        int[] nums5 = {3, -4, -2};
        int[] nums6 = {7, 4, -10, 2};

        System.out.println("\nWant : 4\nWas  : " + s.longestSubarray(nums1));
        System.out.println("\nWant : 5\nWas  : " + s.longestSubarray(nums2));
        System.out.println("\nWant : 2\nWas  : " + s.longestSubarray(nums3));
        System.out.println("\nWant : 2\nWas  : " + s.longestSubarray(nums4));
        System.out.println("\nWant : 3\nWas  : " + s.longestSubarray(nums5));
        System.out.println("\nWant : 3\nWas  : " + s.longestSubarray(nums6));

    }
}