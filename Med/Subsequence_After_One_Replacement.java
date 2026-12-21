/*

You are given two strings s and t consisting of lowercase English letters.

You may choose at most one index in s and replace the character at that index with any lowercase English letter.

Return true if it is possible to make s a subsequence of t; otherwise, return false.


*/
import java.util.*;

class SolutionSubsequence_After_One_Replacement {
    public boolean canMakeSubsequence(String s, String t) {
        HashMap<Character, Deque<Integer>> map = new HashMap<>();
        for (int i = 0; i < t.length(); i++) map.computeIfAbsent(t.charAt(i), k -> new LinkedList<>()).addLast(i);

        int on  = -1;
        int off = -2; 
        for (int i = 0; i < s.length(); i++){
            char curr               = s.charAt(i);
            Deque<Integer> deque    = map.get(s.charAt(i));

            if (off != -2){

                while(deque != null && !deque.isEmpty() && deque.peekFirst() <= off) deque.removeFirst();
                if   (deque != null && deque.isEmpty()) map.remove(curr);
                
                if   (deque == null || deque.isEmpty()) off  = -2;
                else                                    off  = deque.peekFirst();
            }
            if (on != -2 && on + 1 < t.length()){
                if (off == -2) off = on + 1;
                else           off = Math.min(on + 1, off);
            }  

            if (on != -2){
                while(deque != null && !deque.isEmpty() && deque.peekFirst() <= on ) deque.removeFirst();
                if   (deque != null && deque.isEmpty()) map.remove(curr);
                
                if   (deque == null || deque.isEmpty()) on   = -2;
                else                                    on   = deque.peekFirst();
             }


            if (off == -2 && on == -2) return false;
        }

        return on != -2 || off != -2;
    }
}

class Solution_SLOwSolutionSubsequence_After_One_Replacement {
    public int upperBound(List<Integer> list, int num){
        int left = 0;
        int right = list.size();
        while (left < right){
            int mid = left + (right - left) / 2;
            if (list.get(mid) <= num) left  = mid + 1;
            else                      right = mid;
        }
        return left == list.size() ? -1 : list.get(left);
    }

    public boolean canMakeSubsequence(String s, String t) {
        HashMap<Character, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < t.length(); i++){
            char c = t.charAt(i);
            map.computeIfAbsent(c, k -> new ArrayList<>()).add(i);
        }

        int [][] dp = new int [2][s.length() + 1];
        for (int [] row : dp) Arrays.fill(row, -2);
        dp[0][0] = -1;


        for (int i = 1; i <= s.length(); i++) {
            List<Integer> list = map.get(s.charAt(i - 1));
            if (dp[0][i - 1] != -2 && list != null){
                int j = upperBound(list, dp[0][i - 1]);
                if (j != -1) dp[0][i] = j; 
            }
            int best = Integer.MAX_VALUE;
            if (dp[0][i - 1] != -2 && dp[0][i - 1] + 1 < t.length()) best = dp[0][i - 1] + 1;
            if (dp[1][i - 1] != -2 && list != null){
                int j = upperBound(list, dp[1][i - 1]);
                if (j != -1) best = Math.min(best, j);
            }
            if (best != Integer.MAX_VALUE) dp[1][i] = best;
            if (dp[0][i] == -2 && dp[1][i] == -2) return false;

        }
        return dp[0][s.length()] != -2 || dp[1][s.length()] != -2;
    }
}

public class Subsequence_After_One_Replacement {
    public static void main(String[] args) {
        SolutionSubsequence_After_One_Replacement s = new SolutionSubsequence_After_One_Replacement();

        System.out.println("\nWant : true\nWas  : " + s.canMakeSubsequence("cat", "chat"));
        System.out.println("\nWant : false\nWas  : " + s.canMakeSubsequence("plane", "apple"));

        System.out.println("\nWant : false\nWas  : " + s.canMakeSubsequence("qo", "npnmq"));
        
        System.out.println("\nWant : false\nWas  : " + s.canMakeSubsequence("kk", "k"));
        System.out.println("\nWant : true\nWas  : " + s.canMakeSubsequence("jj", "khj"));

        System.out.println("\nWant : false\nWas  : " + s.canMakeSubsequence("mpp", "nrprro"));


    }
}