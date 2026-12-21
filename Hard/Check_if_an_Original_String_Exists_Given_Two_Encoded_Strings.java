import java.util.*;

/*
An original string, consisting of lowercase English letters, can be encoded by the following steps:

-   Arbitrarily split it into a sequence of some number of non-empty substrings.

-   Arbitrarily choose some elements (possibly none) of the sequence, and replace each with its length (as a numeric string).

-   Concatenate the sequence as the encoded string.

For example, one way to encode an original string "abcdefghijklmnop" might be:

-   Split it as a sequence: ["ab", "cdefghijklmn", "o", "p"].

-   Choose the second and third elements to be replaced by their lengths, respectively. The sequence becomes ["ab", "12", "1", "p"].

-   Concatenate the elements of the sequence to get the encoded string: "ab121p".

Given two encoded strings s1 and s2, consisting of lowercase English letters and digits 1-9 (inclusive), 
return true if there exists an original string that could be encoded as both s1 and s2. Otherwise, return false.

Note: The test cases are generated such that the number of consecutive digits in s1 and s2 does not exceed 3.


*/



// lowercase characters 1 case
// digets               3 cases:
//                          -   break the digits into all its sequences
//                          -   match the digits
//                          -   even if matchs, try to delete digit chars to get digit that way

import java.util.HashSet;

class Solution {
    private Set<String> failed = new HashSet<>();
    private boolean dfs(String s1, String s2, int i, int j, int diff){
        if (i == s1.length() && j == s2.length())   return diff == 0;
        String key = i + "," + j + "," + diff;
        if (failed.contains(key))                   return false;
        failed.add(key);
        
        int num = 0;
        for (int p = i; p < s1.length() && Character.isDigit(s1.charAt(p)); p++){
            num = num * 10 + (s1.charAt(p) - '0');
            if (dfs(s1, s2, p + 1, j, diff + num)) return true;
        }

        num = 0;
        for (int p = j; p < s2.length() && Character.isDigit(s2.charAt(p)); p++){
            num = num * 10 + (s2.charAt(p) - '0');
            if (dfs(s1, s2, i, p + 1, diff - num)) return true;
        }

        if (diff > 0 && j < s2.length() && Character.isLowerCase(s2.charAt(j))){
            if (dfs(s1, s2, i, j + 1, diff - 1)) return true;
        }
        else if (diff < 0 && i < s1.length() && Character.isLowerCase(s1.charAt(i))){
            if (dfs(s1, s2, i + 1, j, diff + 1)) return true;
        }
        else if (diff == 0 && i < s1.length() && j < s2.length() 
                && Character.isLowerCase(s1.charAt(i))
                && Character.isLowerCase(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)){
            if (dfs(s1, s2, i + 1, j + 1, 0)) return true;
        }

        return false;

    }

    public boolean possiblyEquals(String s1, String s2) {
        failed.clear();
        return dfs(s1, s2, 0, 0, 0);       
    }
}


public class Check_if_an_Original_String_Exists_Given_Two_Encoded_Strings {
    public static void main(String[] args) {
        
        Solution s = new Solution();

        System.out.println("\nWant : true\nWas  : " + s.possiblyEquals("internationalization", "i18n"));
        System.out.println("\nWant : true\nWas  : " + s.possiblyEquals("l123e", "44"));
        System.out.println("\nWant : false\nWas  : " + s.possiblyEquals("a5b", "c5b"));

        System.out.println("\nWant : false\nWas  : " + s.possiblyEquals("a7b7", "3b32"));


    }   
}
