/*

A distinct string is a string that is present only once in an array.

Given an array of strings arr, and an integer k, return the kth distinct string present in arr. 
If there are fewer than k distinct strings, return an empty string "".

Note that the strings are considered in the order in which they appear in the array.

*/

import java.util.HashMap;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for (String curr : arr) map.put(curr, map.getOrDefault(curr, 0) + 1);
        for (String curr : arr){
            if (map.get(curr) == 1){
                k--;
                if (k == 0) return curr;
            }

        }

        return "";
    }
}

public class Kth_Distinct_String_in_an_Array {
    public static void main(String[] args) {
        Solution s = new Solution();

        String[] arr1 = {"d","b","c","b","c","a"};
        String[] arr2 = {"aaa","aa","a"};
        String[] arr3 = {"a","b","a"};

        System.out.println("\nWant : a\nWas  : " + s.kthDistinct(arr1, 2));
        System.out.println("\nWant : aaa\nWas  : " + s.kthDistinct(arr2, 1));
        System.out.println("\nWant : \nWas  : " + s.kthDistinct(arr3, 3));

    }
}