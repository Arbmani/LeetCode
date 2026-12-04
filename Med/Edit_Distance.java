
/*

Given two strings word1 and word2, return the minimum number of operations required to convert word1 to word2.

You have the following three operations permitted on a word:

-   Insert a character

-   Delete a character

-   Replace a character


*/

class SolutionEdit_Distance {
    public int minDistance(String word1, String word2) {
        if (word1.length() < word2.length()){
            String temp = word1;
            word1 = word2;
            word2 = temp;
        }
        int m = word1.length();
        int n = word2.length();

        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;

        for (int i = 1; i <= m; i++){
            for (int j = 1; j <= n; j++){
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1];
                else{
                    int insert  = dp[i][j - 1] + 1;
                    int delete  = dp[i - 1][j] + 1;
                    int replace = dp[i - 1][j - 1] + 1;
                    
                    dp[i][j] = Math.min(insert, Math.min(replace, delete));
                }
            }
        }

        return dp[m][n];       
    }
}

public class Edit_Distance {
    public static void main(String[] args) {
        SolutionEdit_Distance s = new SolutionEdit_Distance();

        System.out.println("\nWant : 3\nWas  : " + s.minDistance("horse", "ros"));
        System.out.println("\nWant : 5\nWas  : " + s.minDistance("intention", "execution"));

    }
    
}