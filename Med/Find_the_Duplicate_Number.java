class Solution {
    public int findDuplicate(int[] nums) {

        int slow = nums[0];
        int fast = nums[nums[0]];

        while (slow != fast){
            slow = nums[slow];
            fast = nums[nums[fast]];
        }

        slow = 0;
        
        while (slow != fast){
            slow = nums[slow];
            fast = nums[fast];
        }


        return slow;       
    }
}

public class Find_the_Duplicate_Number {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums1 = {1,3,4,2,2};
        int[] nums2 = {3,1,3,4,2};
        int[] nums3 = {3,3,3,3,3};

        System.out.println("\nWant : 2\nWas  : " + s.findDuplicate(nums1));
        System.out.println("\nWant : 3\nWas  : " + s.findDuplicate(nums2));
        System.out.println("\nWant : 3\nWas  : " + s.findDuplicate(nums3));

    }
}