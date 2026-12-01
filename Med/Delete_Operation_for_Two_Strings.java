
/*

Given two strings word1 and word2, return the minimum number of steps required to make word1 and word2 the same.

In one step, you can delete exactly one character in either string.


*/

class Solution {
    public int minDistance(String word1, String word2) {
        if (word1.length() < word2.length()){
            String temp = word1;
            word1 = word2;
            word2 = temp;
        }

        int m = word1.length();
        int n = word2.length();

        int[] prev = new int[n + 1];
        int[] curr = new int[n + 1];
        
        for (int i = 1; i <= m; i++){
            for (int j = 1; j <= n; j++){
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) curr[j] = prev[j - 1] + 1;
                else {
                    curr[j] = Math.max(prev[j], curr[j - 1]);
                }
            }
            int[]temp = prev;
            prev      = curr;
            curr      = temp;

        }
        int lcs = prev[n];

        return m + n - (2*lcs);
    }
}


public class Delete_Operation_for_Two_Strings {
    public static void main(String[] args) {
        Solution s = new Solution();

        System.out.println("\nWant : 2\nWas  : " + s.minDistance("sea", "eat"));
        System.out.println("\nWant : 4\nWas  : " + s.minDistance("leetcode", "etco"));

    }
}
