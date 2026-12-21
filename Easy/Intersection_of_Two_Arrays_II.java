import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> freq1 = new HashMap<>();
        HashMap<Integer, Integer> freq2 = new HashMap<>();

        for (int num : nums1) freq1.put(num, freq1.getOrDefault(num, 0) + 1);
        for (int num : nums2) freq2.put(num, freq2.getOrDefault(num, 0) + 1);
        ArrayList<Integer> ans = new ArrayList<>();
        for (var entry : freq1.entrySet()){
            int key = entry.getKey();
            int val = entry.getValue();
            
            int overlap = Math.min(val, freq2.getOrDefault(key, 0));
            ans.addAll(Collections.nCopies(overlap, key));
        }

        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}

public class Intersection_of_Two_Arrays_II {
    public static void main(String[] args) {
        Solution s = new Solution();

        int [] nums11 = {1,2,2,1};
        int [] nums12 = {2,2};

        int [] nums21 = {4,9,5};
        int [] nums22 = {9,4,9,8,4};


        System.out.println("\nWant : [2,2]\nWas  : " + Arrays.toString(s.intersect(nums11, nums12)));
        System.out.println("\nWant : [4,9]\nWas  : " + Arrays.toString(s.intersect(nums21, nums22)));


    }
    
}
