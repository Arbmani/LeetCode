import java.util.*;
/*

You are given a Directed Acyclic Graph (DAG) with n nodes labeled from 0 to n - 1, 
represented by a 2D array edges, where edges[i] = [ui, vi] indicates a directed edge 
from node ui to vi. Each node has an associated score given in an array score, 
where score[i] represents the score of node i.

You must process the nodes in a valid topological order. 
Each node is assigned a 1-based position in the processing order.

The profit is calculated by summing up the product of 
each node's score and its position in the ordering.

Return the maximum possible profit achievable with an 
optimal topological order.

A topological order of a DAG is a linear ordering of its nodes such 
that for every directed edge u → v, node u comes before v in the ordering.


*/

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int [] prerequisities = new int[n];
        for (int [] edge : edges) {
            int from = edge[0];
            int to   = edge[1];
            prerequisities[to] |= (1 << from);
        }
        int totalStates = 1 << n;
        int allNodes    = totalStates - 1;
        int []dp        = new int[totalStates];
        Arrays.fill(dp, - 1);
        dp[0] = 0;
        
        for (int mask = 0; mask < totalStates; mask++){
            if (dp[mask] == -1) continue;
            int position = Integer.bitCount(mask) + 1;
            for (int node = 0; node < n; node++){
                boolean alreadyProcessed = (mask & (1 << node)) != 0;
                if (alreadyProcessed) continue;

                boolean prerequisitiesSatisfied = (mask & prerequisities[node]) == prerequisities[node];
                if (!prerequisitiesSatisfied) continue;
                int nextMask  = mask | (1 << node);
                int newProfit = dp[mask] + score[node] * position;
                dp[nextMask]  = Math.max(dp[nextMask], newProfit); 
            }
        }

        return dp[allNodes];
    }


    public int maxProfit1(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) pre[e[1]] |= 1 << e[0];
        int full = (1 << n) - 1;
        int [] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++){
            if (dp[mask] < 0) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int rest = full & ~mask; rest != 0; rest &= rest -1){
                int i = Integer.numberOfTrailingZeros(rest);
                if ((mask & pre[i]) != pre[i]) continue;
                int next = mask | (1 << i);
                dp[next] = Math.max(dp[next], dp[mask] + score[i] * pos);
            }
        }
        return dp[full];       
    }
}

public class Maximum_Profit_from_Valid_Topological_Order_in_Dag {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] edges1 = {{0, 1}}; 
        int[][] edges2 = {{0, 1}, {0, 2}}; 
        int[]   score1 = {2, 3};
        int[]   score2 = {1, 6, 3};

        System.out.println("\nWant : 8\nWas  : " + s.maxProfit(2, edges1, score1));
        System.out.println("\nWant : 25\nWas  : " + s.maxProfit(3, edges2, score2));


    }
    
}
