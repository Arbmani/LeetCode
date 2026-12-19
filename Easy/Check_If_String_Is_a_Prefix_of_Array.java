
/*

Given a string s and an array of strings words, determine whether s is a prefix string of words.

A string s is a prefix string of words if s can be made by concatenating 
the first k strings in words for some positive k no larger than words.length.

Return true if s is a prefix string of words, or false otherwise.

*/

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n     = s.length();   
        int left  = 0;

        for (String word : words){
            int right   =  left + word.length();

            if (left == n)                              return true;
            if (right > n)                              return false;
            if (!s.substring(left, right).equals(word)) return false;

            left        = right;
        }


        return (left == n);
    }
}

public class Check_If_String_Is_a_Prefix_of_Array {
    public static void main(String[] args) {
        Solution s = new Solution();

        String [] words1 = {"i","love","leetcode","apples"};
        String [] words2 = {"apples","i","love","leetcode"};

        String [] words3 = {"apples","apples","love","leetcode"};



        System.out.println("\nWant : true\nWas  : " + s.isPrefixString("iloveleetcode", words1));
        System.out.println("\nWant : false\nWas  : " + s.isPrefixString("iloveleetcode", words2));

        System.out.println("\nWant : true\nWas  : " + s.isPrefixString("applesapples", words3));
        System.out.println("\nWant : false\nWas  : " + s.isPrefixString("appleslove", words3));
        
    }
}
