
/*

Given two strings text1 and text2, return the length of their longest common subsequence. 
If there is no common subsequence, return 0.

A subsequence of a string is a new string generated from the original 
string with some characters (can be none) deleted without changing the relative order of the remaining characters.

-   For example, "ace" is a subsequence of "abcde".

A common subsequence of two strings is a subsequence that is common to both strings.

*/

class SolutionLongest_Common_Subsequence {
    public int longestCommonSubsequence(String text1, String text2) {
        if (text1.length() < text2.length()){
            String temp = text1;
            text1       = text2;
            text2       = temp;   
        }

        int [] dp = new int[text2.length() + 1];
        for (int i = 1; i <= text1.length(); i++){
            int prev = 0;
            for (int j = 1; j <= text2.length(); j++){
                int temp = dp[j];

                if (text1.charAt(i - 1) == text2.charAt(j - 1)) dp[j] = prev + 1;
                else                                            dp[j] = Math.max(dp[j], dp[j - 1]);
                prev = temp;
            }
        }
        


        return dp[text2.length()];
    }
}


class Solution_2DLongest_Common_Subsequence {
    public int longestCommonSubsequence(String text1, String text2) {
        if (text1.length() < text2.length()){
            String temp = text1;
            text1       = text2;
            text2       = temp;   
        }

        int [][] dp = new int[text1.length() + 1][text2.length() + 1];

        for (int i = 1; i <= text1.length(); i++){
            for (int j = 1; j <= text2.length(); j++){
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1] + 1;
                else                                            dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }


        return dp[text1.length()][text2.length()];
    }
}

public class Longest_Common_Subsequence {
    public static void main(String[] args) {
        SolutionLongest_Common_Subsequence s = new SolutionLongest_Common_Subsequence();
        System.out.println("\nWant : 3\nWas  : " + s.longestCommonSubsequence("abcde", "ace"));
        System.out.println("\nWant : 3\nWas  : " + s.longestCommonSubsequence("abc", "abc"));
        System.out.println("\nWant : 0\nWas  : " + s.longestCommonSubsequence("abc", "def"));
    }
}