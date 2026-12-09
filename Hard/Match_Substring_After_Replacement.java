import java.util.*;

/*

You are given two strings s and sub. 
You are also given a 2D character array mappings where mappings[i] = [oldi, newi] 
indicates that you may perform the following operation any number of times:

-   Replace a character oldi of sub with newi.

Each character in sub cannot be replaced more than once.

Return true if it is possible to make sub a substring of s by
replacing zero or more characters according to mappings. Otherwise, return false.

A substring is a contiguous non-empty sequence of characters within a string.

*/

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        Map<Character, Set<Character>> map = new HashMap<>();
        for (char c : sub.toCharArray()) map.putIfAbsent(c, new HashSet<>());
        for (char [] row : mappings) {
            if (map.containsKey(row[0])) map.get(row[0]).add(row[1]);
        }

        int subLen = sub.length();
        int sLen   = s.length();
        for (int i = 0; i <= sLen - subLen; i++){
            boolean valid = true;
            for (int j = 0; j < subLen; j++){
                if (sub.charAt(j) != s.charAt(i + j) && !map.get(sub.charAt(j)).contains(s.charAt(i + j))){
                    valid = false;
                    break;
                }
            }
            if (valid) return true;
        }
        
        return false;       
    }
}


public class Match_Substring_After_Replacement {
    public static void main(String[] args) {
        char [][] mappings1 = {{'e','3'},{'t','7'},{'t','8'}};
        char [][] mappings2 = {{'o','0'}};
        char [][] mappings3 = {{'e','3'},{'t','7'},{'t','8'},{'d','b'},{'p','b'}};
        Solution s = new Solution();
        System.out.println("\nWant : true\nWas  : " + s.matchReplacement("fool3e7bar", "leet", mappings1));
        System.out.println("\nWant : false\nWas  : " + s.matchReplacement("fooleetbar", "f00l", mappings2));
        System.out.println("\nWant : true\nWas  : " + s.matchReplacement("Fool33tbaR", "leetd", mappings3));


    }    
}
