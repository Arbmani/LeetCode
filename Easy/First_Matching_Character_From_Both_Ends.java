
/*

You are given a string s of length n consisting of lowercase English letters.

Return the smallest index i such that s[i] == s[n - i - 1].

If no such index exists, return -1

*/

class SolutionFirst_Matching_Character_From_Both_Ends {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i < (n + 1) / 2; i++){
            if (s.charAt(i) == s.charAt(n - (i + 1))) return i;
        }
        return -1;
    }
}


public class First_Matching_Character_From_Both_Ends {
    public static void main(String[] args) {
        SolutionFirst_Matching_Character_From_Both_Ends s = new SolutionFirst_Matching_Character_From_Both_Ends();
        System.out.println("\nWant : 1\nWas  : " + s.firstMatchingIndex("abcacbd"));
        System.out.println("\nWant : 1\nWas  : " + s.firstMatchingIndex("abc"));
        System.out.println("\nWant : -1\nWas  : " + s.firstMatchingIndex("abcdab"));


    }
}
