import java.util.*;

class Solution {
    class Key {
        final int[] freq;
        Key(int[] freq){
            this.freq = freq.clone();
        }

        @Override
        public boolean equals(Object o){
            return o instanceof Key k && Arrays.equals(freq, k.freq);
        }
        @Override
        public int hashCode(){
            return Arrays.hashCode(freq);
        }

    }


    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<Key, List<String>> map = new HashMap<>();
        for (String str : strs){
            int[] freq = new int[26];
            for (char c : str.toCharArray()) freq[c - 'a']++;
            Key key = new Key(freq);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        List<List<String>> ans = new ArrayList<>();
        for (var group : map.values()) ans.add(group);
        
        return ans;
    }
}


public class Group_Anagrams {
    public static void main(String[] args) {
        String [] strs1 = {"eat","tea","tan","ate","nat","bat"};
        String [] strs2 = {""};
        String [] strs3 = {"a"};
        Solution s = new Solution();
        System.out.println("\nWant : [[bat],[nat,tan],[ate,eat,tea]]\nWas  : " + (s.groupAnagrams(strs1)));
        System.out.println("\nWant : [[]]\nWas  : " + (s.groupAnagrams(strs2)));
        System.out.println("\nWant : [[a]]\nWas  : " + (s.groupAnagrams(strs3)));

    }
}
