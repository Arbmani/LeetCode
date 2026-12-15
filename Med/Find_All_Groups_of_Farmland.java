import java.util.ArrayList;
import java.util.Arrays;

/*

You are given a 0-indexed m x n binary matrix land where a 0 represents a 
hectare of forested land and a 1 represents a hectare of farmland.

To keep the land organized, there are designated rectangular areas of 
hectares that consist entirely of farmland. These rectangular areas are 
called groups. No two groups are adjacent, meaning farmland in one group 
is not four-directionally adjacent to another farmland in a different group.

land can be represented by a coordinate system where the top left corner 
of land is (0, 0) and the bottom right corner of land is (m-1, n-1). 
Find the coordinates of the top left and bottom right corner of each 
group of farmland. A group of farmland with a top left corner at (r1, c1) 
and a bottom right corner at (r2, c2) is represented by the 4-length array [r1, c1, r2, c2].

Return a 2D array containing the 4-length arrays described above 
for each group of farmland in land. If there are no groups of farmland, 
return an empty array. You may return the answer in any order.


*/

class Solution {
    public void findCorrners(int[][] land, int row, int col, int[] corners){
        int rows = land.length, cols = land[0].length;
        if (row < 0 || row >= rows || col < 0 || col >= cols || land[row][col] == 0) return;
        land[row][col] = 0;
        if (row < corners[0]) corners[0] = row;
        if (col < corners[1]) corners[1] = col;
        
        if (row > corners[2]) corners[2] = row;
        if (col > corners[3]) corners[3] = col;
        

        findCorrners(land, row - 1, col, corners);
        findCorrners(land, row + 1, col, corners);
        findCorrners(land, row, col + 1, corners);
        findCorrners(land, row, col - 1, corners);
        
    }


    public int[][] findFarmland(int[][] land) {
        int rows = land.length, cols = land[0].length;
        ArrayList<int[]> ans = new ArrayList<>();
        for (int row = 0; row < rows; row++){
            for (int col = 0; col < cols; col++){
                if(land[row][col] == 1){
                    int [] corrners = new int[]{row, col, row, col};
                    ans.add(corrners);
                    findCorrners(land, row, col, corrners);
                }
            }
        }


        return ans.toArray(new int[0][]);
    }
}

public class Find_All_Groups_of_Farmland {
    public static void main(String[] args) {
        Solution s = new Solution();


        int [][] land1 = {{1,0,0}, {0,1,1}, {0,1,1}};
        int [][] land2 = {{1,1}, {1,1}};
        int [][] land3 = {{0}};

        int [][] land4 = {{1,1}, {0,0}};

        System.out.println("\nWant : [[0,0,0,0],[1,1,2,2]]\nWas  : " + Arrays.deepToString(s.findFarmland(land1)));
        System.out.println("\nWant : [[0,0,1,1]]\nWas  : " + Arrays.deepToString(s.findFarmland(land2)));
        System.out.println("\nWant : []\nWas  : " + Arrays.deepToString(s.findFarmland(land3)));

        System.out.println("\nWant : [[0,0,0,1]]\nWas  : " + Arrays.deepToString(s.findFarmland(land4)));


    }
}