
/*

You are given a 0-indexed integer array nums of length n.

The average difference of the index i is the absolute difference 
between the average of the first i + 1 elements of nums and the 
average of the last n - i - 1 elements. Both averages should be rounded down to the nearest integer.

Return the index with the minimum average difference. If there are multiple such indices, return the smallest one.

Note:

-   The absolute difference of two numbers is the absolute value of their difference.

-   The average of n elements is the sum of the n elements divided (integer division) by n.

-   The average of 0 elements is considered to be 0.

*/

class SolutionMinimum_Average_Difference{
    public int minimumAverageDifference(int[] nums) {
        long sum  = 0, left = 0, minDiff = Long.MAX_VALUE;
        int index = 0, n = nums.length;

        for (int num : nums) sum += num;
        for (int i = 0; i < n; i++){
            left += nums[i];
            long right = sum - left;
            long diff  = Math.abs(left / (i + 1) - (i == n - 1 ? 0 : right / (n - i - 1)));
            if (diff < minDiff){
                minDiff = diff;
                index = i;
                if (minDiff == 0) return index;
            }
        }

        return index;    
    }
}


class slow_and_more_memory_Minimum_Average_Difference {
    public int minimumAverageDifference(int[] nums) {
        int   n   = nums.length;
        long[] dp  = new long[n + 1];
        
        for (int i = 0; i < n; i++) dp[i + 1] = dp[i] + nums[i];
        long   sum = dp[n];
        long   ans = Math.abs(sum / n);
        int index = n - 1;
        for (int i = n - 1; i > 0; i--){
            long average = Math.abs((dp[i] / i) - (sum - dp[i]) / (n - i));
            if (ans >= average){
                ans     = average;
                index   = i - 1; 
            }
        }

        return index;    
    }
}

public class Minimum_Average_Difference{
    public static void main(String[] args) {
        SolutionMinimum_Average_Difference s = new SolutionMinimum_Average_Difference();

        int[] nums0 = {1,2,3,4,5};
        int[] nums1 = {2,5,3,9,5,3};
        int[] nums2 = {0};
        int[] nums3 = {1};
        int[] nums4 = {0,0,0,0,0};

        System.out.println("\nWant : 3\nWas  : " + s.minimumAverageDifference(nums1));
        System.out.println("\nWant : 0\nWas  : " + s.minimumAverageDifference(nums2));
        System.out.println("\nWant : 0\nWas  : " + s.minimumAverageDifference(nums3));
        System.out.println("\nWant : 0\nWas  : " + s.minimumAverageDifference(nums0));
        System.out.println("\nWant : 0\nWas  : " + s.minimumAverageDifference(nums4));

    }
}