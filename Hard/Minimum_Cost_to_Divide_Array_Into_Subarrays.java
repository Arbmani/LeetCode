import java.util.*;
/*

You are given two integer arrays, nums and cost, of the same size, and an integer k.

You can divide nums into subarrays. The cost of the ith subarray consisting of elements nums[l..r] is:

-   (nums[0] + nums[1] + ... + nums[r] + k * i) * (cost[l] + cost[l + 1] + ... + cost[r]).

Note that i represents the order of the subarray: 1 for the first subarray, 2 for the second, and so on.

Return the minimum total cost possible from any valid division.


*/


class Solution {

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long [] numsPrefix = new long[n + 1];
        long [] costPrefix = new long[n + 1];

        for (int i = 0; i < n; i++){
            numsPrefix[i + 1] = numsPrefix[i] + nums[i];
            costPrefix[i + 1] = costPrefix[i] + cost[i];
        }
        long [] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= n; i++){
            for (int j = 0; j < i; j++){
                long cand = dp[j] + numsPrefix[i] * (costPrefix[i] - costPrefix[j]) + (long) k * (costPrefix[n] - costPrefix[j]);
                if (cand < dp[i]) dp[i] = cand;
            }
        }

        return dp[n];
    }
}

class SolutionTrash {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int     n          = nums.length;
        long [] numsPrefix = new long[n + 1];
        long [] costPrefix = new long[n + 1];
        long [] prev       = new long[n + 1];
        Arrays.fill(prev, Long.MAX_VALUE);


        for (int i = 0; i < n; i++){
            numsPrefix[i + 1] = numsPrefix[i] + nums[i];
            costPrefix[i + 1] = costPrefix[i] + cost[i];
        }
        prev[0]     = 0;
        long best   = Long.MAX_VALUE;
        for (int m = 1; m <= n; m++){
            long [] cur = new long[n + 1];
            Arrays.fill(cur, Long.MAX_VALUE);
            for (int i = m; i <= n; i++){
                for (int j = m - 1; j < i; j++){
                    if (prev[j] == Long.MAX_VALUE) continue;
                    long cand = prev[j] + numsPrefix[i] * (costPrefix[i] - costPrefix[j]) + (long) k * (costPrefix[n] - costPrefix[j]);
                    if (cand < cur[i]) cur[i] = cand;
                }
            }
            long withM = cur[n];
            if (withM >= best) break;
            best = withM;
            prev = cur;
        }
        return best;   
    }
}


public class Minimum_Cost_to_Divide_Array_Into_Subarrays {
    public static void main(String[] args) {
        int [] nums1 = {3, 1, 4};
        int [] nums2 = {4,8,5,1,14,2,2,12,1};

        int [] cost1 = {4,6,6};
        int [] cost2 = {7,2,8,4,2,2,1,1,2};
        Solution s = new Solution();
        System.out.println("\nWant : 110\nWas  : " + s.minimumCost(nums1, cost1, 1));
        System.out.println("\nWant : 985\nWas  : " + s.minimumCost(nums2, cost2, 7));

    }    
}
