class SolutionLongest_Increasing_Subsequence {
    public int lengthOfLIS(int[] nums) {

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        int ans = 1;

        for (int i = 1; i < nums.length; i++){
            int left = 0, right = ans, num  = nums[i];

            while (left < right){
                int mid = left + (right - left) / 2;
                if (dp[mid] < num) left  = mid + 1;
                else               right = mid; 
            }
            if (left == ans){
                dp[ans] = num; 
                ans++;
            }  else {
                dp[left] = num;
            }

        }

        
        return ans;
    }
}

public class Longest_Increasing_Subsequence {
    public static void main(String[] args) {
        SolutionLongest_Increasing_Subsequence s = new SolutionLongest_Increasing_Subsequence();

        int[] nums1 = {10,9,2,5,3,7,101,18};
        int[] nums2 = {0,1,0,3,2,3};
        int[] nums3 = {7,7,7,7,7,7,7};
        
        System.out.println("\nWant : 4\nWas  : " + s.lengthOfLIS(nums1));
        System.out.println("\nWant : 4\nWas  : " + s.lengthOfLIS(nums2));
        System.out.println("\nWant : 1\nWas  : " + s.lengthOfLIS(nums3));
    }
}