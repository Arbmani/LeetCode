
/*

You are given a 0-indexed string s that has lowercase English letters in its 
even indices and digits in its odd indices.

You must perform an operation shift(c, x), where c is a character and x 
is a digit, that returns the xth character after c.

-   For example, shift('a', 5) = 'f' and shift('x', 0) = 'x'.

For every odd index i, you want to replace the digit s[i] 
with the result of the shift(s[i-1], s[i]) operation.

Return s after replacing all digits. 
It is guaranteed that shift(s[i-1], s[i]) will never exceed 'z'.

Note that shift(c, x) is not a preloaded function, 
but an operation to be implemented as part of the solution.

*/

class Solution {
    public String replaceDigits(String s) {
        char [] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i += 2) chars[i] = (char) (chars[i - 1] + chars[i] - '0');
        return new String(chars);
    }
}

class SolutionSlow {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++)
            if (Character.isDigit(s.charAt(i))) sb.append((char) (s.charAt(i - 1) + Character.getNumericValue(s.charAt(i))));
            else                                sb.append(s.charAt(i));
        
            

        return sb.toString();
    }
}

public class Replace_All_Digits_with_Characters {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("\nWant : abcdef\nWas  : " + s.replaceDigits("a1c1e1"));
        System.out.println("\nWant : abbdcfdhe\nWas  : " + s.replaceDigits("a1b2c3d4e"));
    }
}