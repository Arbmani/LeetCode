
/*

You are given a string s consisting of lowercase English letters.

You must repeatedly perform the following operation while the string s has at least two consecutive characters:

-   Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, 
    in either order (e.g., 'a' and 'b', or 'b' and 'a').

-   Shift the remaining characters to the left to fill the gap.

Return the resulting string after no more operations can be performed.

Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.


*/

class SolutionResulting_String_After_Adjacent_Removals {

    public boolean isPair(char a, char b){
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;

    }

    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (char c : s.toCharArray()){
            if (stack.length() > 0 && isPair(stack.charAt(stack.length() - 1), c)){
                stack.deleteCharAt(stack.length() - 1);
            } else {
                stack.append(c);
            }
        }
        return stack.toString();
    }
} 

public class Resulting_String_After_Adjacent_Removals{
    public static void main(String[] args) {
        SolutionResulting_String_After_Adjacent_Removals s = new SolutionResulting_String_After_Adjacent_Removals();
        
        System.out.println("\nWant : c\nWas  : " + s.resultingString("abc"));
        System.out.println("\nWant : \nWas  : " + s.resultingString("adcb"));
        System.out.println("\nWant : db\nWas  : " + s.resultingString("zadb"));


    }
}