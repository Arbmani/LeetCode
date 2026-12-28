import java.util.*;
/*

You are given an integer array lights of length n, 
representing positions 0 through n - 1 on a road.

For each position i:

-   If lights[i] = v, where v > 0, there is a working bulb at position i that 
    illuminates every position from max(0, i - v) to min(n - 1, i + v), inclusive.

-   If lights[i] = 0, there is no working bulb at position i.

A position is visible if it is illuminated by at least one working bulb.

You may install additional bulbs at any positions. 
Each additional bulb installed at position j illuminates positions from max(0, j - 1) to min(n - 1, j + 1), inclusive.

Return the minimum number of additional bulbs required to make every position on the road visible.


*/


class Solution {
    public int minLights(int[] lights) {
        int    n    = lights.length;
        int [] diff = new int[n + 1];

        for (int i = 0; i < n; i++){
            if (lights[i] > 0){
                int left  = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--; 
            }
        }

        int ans        = 0;
        int coverage   = 0;
        int addedReach = -1;

        for (int i = 0; i < n; i++){
            coverage += diff[i];
            if (coverage > 0 || i <= addedReach){
                continue;
            }
            ans++;
            addedReach = Math.min(n - 1, i + 2);
        }
        return ans;
    }
}


public class Minimum_Lights_to_Illuminate_a_Road {
    public static void main(String[] args) {
        Solution s = new Solution();

        int[] lights1 = {0,0,0,0};
        int[] lights2 = {0,0,0,2,0};

        System.out.println("\nWant : 2\nWas  : " + s.minLights(lights1));
        System.out.println("\nWant : 1\nWas  : " + s.minLights(lights2));

    }
    
}
