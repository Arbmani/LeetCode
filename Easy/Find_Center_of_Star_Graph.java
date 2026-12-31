import java.util.*;
/*

There is an undirected star graph consisting of n nodes labeled from 1 to n. 
A star graph is a graph where there is one center node and exactly n - 1 
edges that connect the center node with every other node.

You are given a 2D integer array edges where each edges[i] = [ui, vi] 
indicates that there is an edge between the nodes ui and vi. 
Return the center of the given star graph.

*/


class Solution {
    public int findCenter(int[][] edges) {
        int u = edges[0][0], v = edges[0][1];
        return (u == edges[1][0] || u == edges[1][1]) ? u : v;
    }
}

class Solution_dedcent_Find_Center_of_Star_Graph {
    public int findCenter(int[][] edges) {
        int nodes = edges.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int [] edge : edges){
            int v = edge[0], u = edge[1];
            map.put(v, map.getOrDefault(v, 0) + 1);
            map.put(u, map.getOrDefault(u, 0) + 1);
            if (map.get(v) == nodes) return v;
            if (map.get(u) == nodes) return u;
        }   
        
        return -1;
    }
}

class Solution_slow_Find_Center_of_Star_Graph {
    public int findCenter(int[][] edges) {
        int nodes = edges.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int node = 0; node <= nodes + 1; node++) adj.add(new ArrayList<>());
        for (int[] edge : edges){
            int u = edge[0], v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
            if (adj.get(u).size() == nodes) return u;
            if (adj.get(v).size() == nodes) return v;

        }



        return -1;        
    }
}
public class Find_Center_of_Star_Graph{
    public static void main(String[] args) {
        Solution s = new Solution();

        int [][] edges1 = {{1, 2}, {2, 3}, {4, 2}};
        int [][] edges2 = {{1, 2}, {5, 1}, {1, 3}, {1, 4}};

        System.out.println("\nWant : 2\nWas  : " + s.findCenter(edges1));
        System.out.println("\nWant : 1\nWas  : " + s.findCenter(edges2));
    }
}