import java.util.*;

/*

There is a hotel with n rooms. The rooms are represented by a 2D integer array 
rooms where rooms[i] = [roomIdi, sizei] denotes that there is a room with room
number roomIdi and size equal to sizei. Each roomIdi is guaranteed to be unique.

You are also given k queries in a 2D array queries where queries[j] = [preferredj, minSizej]. 
The answer to the jth query is the room number id of a room such that:

-   The room has a size of at least minSizej, and

-   abs(id - preferredj) is minimized, where abs(x) is the absolute value of x.

If there is a tie in the absolute difference, then use the room with the 
smallest such id. If there is no such room, the answer is -1.

Return an array answer of length k where answer[j] contains the answer to the jth query.


*/

class Solution {
    public int[] closestRoom(int[][] rooms, int[][] queries) {
        int k = queries.length;
        Arrays.sort(rooms, (a, b) -> Integer.compare(b[1], a[1]));
        Integer[] order = new Integer[k];
        for (int i = 0; i < k;i++) order[i] = i;
        Arrays.sort(order, (a, b) -> Integer.compare(queries[b][1], queries[a][1]));
        TreeSet<Integer> ids = new TreeSet<>();
        int [] ans  = new int[k];
        int    next = 0;

        for (int query : order) {
            int preferred = queries[query][0], minSize = queries[query][1];

            while (next < rooms.length && rooms[next][1] >= minSize) ids.add(rooms[next++][0]);
            
            Integer lo = ids.floor(preferred), hi = ids.ceiling(preferred);
            if      (lo == null) ans[query] = hi == null ? -1 : hi;
            else if (hi == null) ans[query] = lo;
            else                 ans[query] = preferred - lo <= hi - preferred ? lo : hi;
        }
        return ans;
    }
}
public class Closest_Room{
    public static void main(String[] args) {
        Solution s = new Solution();

        int [][] rooms1     = {{2,2},{1,2},{3,2}};
        int [][] queries1   = {{3,1},{3,3},{5,2}};

        int [][] rooms2     = {{1,4},{2,3},{3,5},{4,1},{5,2}};
        int [][] queries2   = {{2,3},{2,4},{2,5}};

        System.out.println("\nWant : [3, -1, 3]\nWas  : " + Arrays.toString(s.closestRoom(rooms1, queries1)));
        System.out.println("\nWant : [2, 1, 3]\nWas  : " + Arrays.toString(s.closestRoom(rooms2, queries2)));

    }
}