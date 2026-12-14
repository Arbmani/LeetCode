import java.util.*;

/*

A farmer has a rectangular grid of land with m rows and n columns that can be divided into unit cells. 
Each cell is either fertile (represented by a 1) or barren (represented by a 0). 
All cells outside the grid are considered barren.

A pyramidal plot of land can be defined as a set of cells with the following criteria:

1.  The number of cells in the set has to be greater than 1 and all cells must be fertile.

2.  The apex of a pyramid is the topmost cell of the pyramid. 
    The height of a pyramid is the number of rows it covers. 
    Let (r, c) be the apex of the pyramid, and its height be h. 
    Then, the plot comprises of cells (i, j) where r <= i <= r + h - 1 and c - (i - r) <= j <= c + (i - r).

An inverse pyramidal plot of land can be defined as a set of cells with similar criteria:

1.  The number of cells in the set has to be greater than 1 and all cells must be fertile.

2.  The apex of an inverse pyramid is the bottommost cell of the inverse pyramid. 
    The height of an inverse pyramid is the number of rows it covers. 
    Let (r, c) be the apex of the pyramid, and its height be h. 
    Then, the plot comprises of cells (i, j) where r - h + 1 <= i <= r and c - (r - i) <= j <= c + (r - i).
    Some examples of valid and invalid pyramidal (and inverse pyramidal) plots 
    are shown below. Black cells indicate fertile cells.

*/


//  Max 100_000 Number of grid cells
//  Probably a better solution than O((r*c)^2)


class Solution {

    public int counter(int [][] grid){
        int rows = grid.length, cols = grid[0].length;
        int ans = 0;
        for (int row = 0; row < rows; row++){
            int counter = 0;
            for (int col = 0; col < cols; col++){
                if (grid[row][col] == 1) counter++;
                else                     counter = 0;
                
                if (counter > 2){
                    if (row > 0 && grid[row - 1][col - 1] >= 1){

                        int oldtris = Math.max(0, Math.min(grid[row - 1][col - 1] - 1, (counter - 3) / 2));
                        ans += (1 + oldtris);
                        grid[row][col] += 1 + oldtris;
                    }
                }
            }
        }
        return ans;
    }

    public int countPyramids(int[][] grid) {
        int [][] reversed = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) reversed[i] = grid[grid.length - 1 - i].clone();
        return counter(grid) + counter(reversed);
    }
}

class SolutionSLOWAF {

    public int counter(int [][] grid){
        int rows = grid.length, cols = grid[0].length;
        int ans = 0;
        HashMap<Integer, Integer> OLDtriangles = new HashMap<>();
        for (int row = 0; row < rows; row++){
            HashMap<Integer, Integer>  NEWtriangles = new HashMap<>();
            int counter = 0;
            //while (row > 0 && col < cols && grid[row][col] == 1){
            for (int col = 0; col < cols; col++){
                if (grid[row][col] == 1) counter++;
                else                     counter = 0;
                
                if (counter > 2){
                    if (row > 0 && grid[row - 1][col - 1] == 1){
                        NEWtriangles.put(col, 1);
                        int oldtris = Math.max(0, Math.min(OLDtriangles.getOrDefault(col - 1, 0), (counter - 3) / 2));
                        ans += (1 + oldtris);
                        NEWtriangles.put(col, 1 + oldtris);
                    }
                }
            }


            OLDtriangles = NEWtriangles;
        }
        


        return ans;
    }

    public int countPyramids(int[][] grid) {
        int [][] reversed = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) reversed[i] = grid[grid.length - 1 - i];


        return counter(grid) + counter(reversed);
    }
}

public class Count_Fertile_Pyramids_in_a_Land {
    public static void main(String[] args) {
        Solution s = new Solution();

        int [][] grid1 = {{0,1,1,0}, {1,1,1,1}};
        int [][] grid2 = {{1,1,1}, {1,1,1}};
        int [][] grid3 = {{1,1,1,1,0}, {1,1,1,1,1}, {1,1,1,1,1}, {0,1,0,0,1}};

        System.out.println("\nWant : 2\nWas  : " + s.countPyramids(grid1));
        System.out.println("\nWant : 2\nWas  : " + s.countPyramids(grid2));
        System.out.println("\nWant : 13\nWas  : " + s.countPyramids(grid3));


    }
}