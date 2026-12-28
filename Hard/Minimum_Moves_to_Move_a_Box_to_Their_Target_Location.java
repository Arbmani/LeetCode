import java.util.*;
/*

A storekeeper is a game in which the player pushes boxes around 
in a warehouse trying to get them to target locations.

The game is represented by an m x n grid of characters 
grid where each element is a wall, floor, or box.

Your task is to move the box 'B' to the target 
position 'T' under the following rules:

-   The character 'S' represents the player. The player can move up, 
    down, left, right in grid if it is a floor (empty cell).

-   The character '.' represents the floor which means a free cell to walk.

-   The character '#' represents the wall which means an obstacle (impossible to walk there).

-   There is only one box 'B' and one target cell 'T' in the grid.

-   The box can be moved to an adjacent free cell by standing next to the box 
    and then moving in the direction of the box. This is a push.

-   The player cannot walk through the box.

Return the minimum number of pushes to move the box to the target. If there is no way to reach the target, return -1.


*/



class Solution {
    public int minPushBox(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int box = 0, player = 0, target = 0;

        for (int r = 0; r < m; r++){
            for (int c = 0; c < n; c++){
                if (grid[r][c] == 'B') box      = r * n + c;
                if (grid[r][c] == 'S') player   = r * n + c;
                if (grid[r][c] == 'T') target   = r * n + c; 
            }
        }
        int         cells  = m * n;
        boolean[]   closed = new boolean[cells * cells];
        int  [][]   dirs   = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        
        ArrayDeque<int[]> current = new ArrayDeque<>();
        ArrayDeque<int[]> next    = new ArrayDeque<>();
        current.add(new int[]{box, player, 0});

        while(!current.isEmpty()){
            int [] s = current.poll();
            int    b = s[0], p = s[1], g = s[2];
            if    (b == target) return g;
            int key = b * cells + p;
            if (!closed[key]){
                closed[key] = true;
                for (int [] d : dirs){
                    int r = p / n + d[0], c = p % n + d[1];
                    if (!free(grid, r, c)) continue;
                    int np = r * n + c;
                    if (np != b){
                        if(!closed[b * cells + np]) current.add(new int []{b, np, g});
                        continue;
                    }

                    int br = r + d[0], bc = c + d[1];
                    if (!free(grid, br, bc)) continue;
                    int nb = br * n + bc;
                    if (closed[nb * cells + np]) continue;
                    boolean closer = h(nb, target, n) < h(b, target, n);
                    (closer ? current : next).add(new int[]{nb, np, g + 1});
                }
            }
            if (current.isEmpty()){
                ArrayDeque<int[]> tmp   = current;
                current                 = next;
                next                    = tmp;
            }
        }


        return -1;       
    }


    private boolean free(char[][] grid, int r, int c) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && grid[r][c] != '#';
    }

    private int h(int box, int target, int n){
        return Math.abs(box / n - target / n) + Math.abs(box % n - target % n);
    }

}

public class Minimum_Moves_to_Move_a_Box_to_Their_Target_Location {
    public static void main(String[] args) {
        Solution s = new Solution();

        char[][] grid1 =   {{'#','#','#','#','#','#'},
                            {'#','T','#','#','#','#'},
                            {'#','.','.','B','.','#'},
                            {'#','.','#','#','.','#'},
                            {'#','.','.','.','S','#'},
                            {'#','#','#','#','#','#'}};

        char[][] grid2 =   {{'#','#','#','#','#','#'},
                            {'#','T','#','#','#','#'},
                            {'#','.','.','B','.','#'},
                            {'#','#','#','#','.','#'},
                            {'#','.','.','.','S','#'},
                            {'#','#','#','#','#','#'}};

        char[][] grid3 =   {{'#','#','#','#','#','#'},
                            {'#','T','.','.','#','#'},
                            {'#','.','#','B','.','#'},
                            {'#','.','.','.','.','#'},
                            {'#','.','.','.','S','#'},
                            {'#','#','#','#','#','#'}};

        System.out.println("\nWant : 3\nWas  : " + s.minPushBox(grid1));
        System.out.println("\nWant : -1\nWas  : " + s.minPushBox(grid2));
        System.out.println("\nWant : 5\nWas  : " + s.minPushBox(grid3));

                    
    }    
}
