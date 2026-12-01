import java.util.*;

/*

Given a string s and a dictionary of strings wordDict, 

return true if s can be segmented into a space-separated sequence of one or more dictionary words.

Note that the same word in the dictionary may be reused multiple times in the segmentation.



*/

class SolutionwordBreak {

    private Trei root = new Trei( false);

    private class Trei {
        boolean terminal;
        Trei [] children;

        Trei(boolean terminal){
            this.terminal   = terminal;
            this.children   = new Trei[26];
        }
    }
    public void insert(String word){
        Trei cur = root;
        for (char ch : word.toCharArray()){
            int i = ch - 'a';
            if (cur.children[i] == null) cur.children[i] = new Trei(false);
            cur = cur.children[i];
        }
        cur.terminal = true;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        for (String word : wordDict) insert(word);

        Queue<Integer> que = new ArrayDeque<>();
        boolean[] visited  = new boolean[s.length() + 1];

        que.offer(0);
        visited[0] = true;

        while (!que.isEmpty()){
            int index = que.poll();
            if (index == s.length()) return true;

            Trei cur = root;

            for (int i = index; i < s.length(); i++){
                int c = s.charAt(i) - 'a';
                if (cur.children[c] == null) break;
                cur = cur.children[c];
                if (cur.terminal && !visited[i + 1]){
                    que.offer(i + 1);
                    visited[i + 1] = true;
                }
            }
        }

        return false;
    }
}


class Solution_slowwordBreak {
    public boolean wordBreak(String s, List<String> wordDict) {

        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;

        for (int i = 0; i < s.length(); i++){

            for (String word : wordDict){
                if (word.length() > (i + 1) || !dp[(i + 1) - word.length()]) continue;
                if (s.substring(i + 1 - word.length(), i + 1).equals(word)) dp[i + 1] = true;
            }

        }

        return dp[s.length()];
    }
}

public class Word_Break{
    public static void main(String[] args) {
        SolutionwordBreak s = new SolutionwordBreak();

        List<String> wordDict1 = Arrays.asList("leet", "code");
        List<String> wordDict2 = Arrays.asList("apple","pen");
        List<String> wordDict3 = Arrays.asList("cats","dog","sand","and","cat");

        System.out.println("\nWant : true\nWas  : " + s.wordBreak("leetcode", wordDict1));
        System.out.println("\nWant : true\nWas  : " + s.wordBreak("applepenapple", wordDict2));
        System.out.println("\nWant : false\nWas  : " + s.wordBreak("catsandog", wordDict3));


    }
}