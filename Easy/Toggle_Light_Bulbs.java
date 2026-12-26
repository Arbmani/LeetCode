import java.util.*;

/*

You are given an array bulbs of integers between 1 and 100.

There are 100 light bulbs numbered from 1 to 100. 
All of them are switched off initially.

For each element bulbs[i] in the array bulbs:

-   If the bulbs[i]th light bulb is currently off, switch it on.

-   Otherwise, switch it off.

Return the list of integers denoting the light bulbs that are on in the end, 
sorted in ascending order. If no bulb is on, return an empty list.

*/

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[]       lights = new boolean[101];
        List<Integer>   ans    = new ArrayList<>();
        
        for (int bulb : bulbs)             lights[bulb] = !lights[bulb];
        for (int i = 1; i <= 100; i++) if (lights[i]) ans.add(i);

        return ans;
    }
}


class Solution_Slow_Toggle_Light_Bulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for (Integer bulb : bulbs) map.put(bulb, map.getOrDefault(bulb, 0) + 1);
        for (var entry : map.entrySet()) if (entry.getValue() % 2 == 1) ans.add(entry.getKey());
        ans.sort(Comparator.naturalOrder());
        return ans;
    }
}

public class Toggle_Light_Bulbs {
    public static void main(String[] args) {
        Solution s = new Solution();
        List<Integer> bulbs1 = List.of(10,30,20,10);
        List<Integer> bulbs2 = List.of(100,100);


        System.out.println("\nWant : [20,30]\nWas  : " + s.toggleLightBulbs(bulbs1));
        System.out.println("\nWant : []\nWas  : " + s.toggleLightBulbs(bulbs2));

    }
}