import java.util.*;

/*

An array nums of length n is beautiful if:

-   nums is a permutation of the integers in the range [1, n].

-   For every 0 <= i < j < n, there is no index k with i < k < j where 2 * nums[k] == nums[i] + nums[j].

Given the integer n, return any beautiful array nums of length n. There will be at least one valid answer for the given n.


*/

class Solution {
    public int[] beautifulArray(int n) {
        int [] res = {1};
        while (res.length < n) {
            int [] next = new int[Math.min(n, res.length * 2)];
            int    i    = 0;

            for (int x : res)   if (2 * x - 1 <= n) next[i++] = 2 * x - 1;
            for (int x : res)   if (2 * x     <= n) next[i++] = 2 * x;
            res = next;
        }
        return res;
    }
}

// cur * 2 != 

public class Beautiful_Array {
    public static void main(String[] args) {
        Solution s = new Solution();
        
        System.out.println("\nWant : [1]\nWas  : " + Arrays.toString(s.beautifulArray(1)));
        System.out.println("\nWant : [1, 2]\nWas  : " + Arrays.toString(s.beautifulArray(2)));

        

        System.out.println("\nWant : [2,1,4,3]\nWas  : " + Arrays.toString(s.beautifulArray(4)));
        System.out.println("\nWant : [3,1,2,5,4]\nWas  : " + Arrays.toString(s.beautifulArray(5)));


    }
}