import java.util.*;
/*

The appeal of a string is the number of distinct characters found in the string.

-   For example, the appeal of "abbca" is 3 
    because it has 3 distinct characters: 'a', 'b', and 'c'.

    Given a string s, return the total appeal of all of its substrings.

A substring is a contiguous sequence of characters within a string.

*/

class Solution {
    public long appealSum(String s) {
        int [] last = new int [26];
        Arrays.fill(last, -1);

        long ans  = 0;
        long curr = 0;

        for (int i = 0; i < s.length(); i++){
            int cVal   = s.charAt(i) - 'a';
            curr      += i - last[cVal];
            last[cVal] = i;
            ans       += curr;
        }
        return ans;
    }
}

public class Total_Appeal_of_A_String {
    public static void main(String[] args) {
        Solution s = new Solution();


        System.out.println("\nWant : 28\nWas  : " + s.appealSum("abbca"));
        System.out.println("\nWant : 20\nWas  : " + s.appealSum("code"));
    }
}
