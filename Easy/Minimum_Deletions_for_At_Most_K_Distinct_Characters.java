import java.util.*;

/*

You are given a string s consisting of lowercase English letters, and an integer k.

Your task is to delete some (possibly none) of the characters in the 
string so that the number of distinct characters in the resulting string is at most k.

Return the minimum number of deletions required to achieve this.

*/

class Solution {
    public int minDeletion(String s, int k) {
        int [] freq = new int[26];
        for (char c : s.toCharArray()) freq[c - 'a']++;
        Arrays.sort(freq);  
        int ans = 0;
        for (int i = 0; i < 26; i++){
            if (freq[i] == 0) continue;
            if ((25 - i) < k) return ans;
            ans += freq[i];
        }
        

        return ans;        
    }
}

public class Minimum_Deletions_for_At_Most_K_Distinct_Characters{
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("\nWant : 1\nWas  : " + s.minDeletion("abc",   2));
        System.out.println("\nWant : 0\nWas  : " + s.minDeletion("aabb",  2));
        System.out.println("\nWant : 2\nWas  : " + s.minDeletion("yyyzz", 1));


    }
}