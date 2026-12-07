import java.util.*;


/*

You are given a 0-indexed 2D integer array pairs where pairs[i] = [starti, endi]. 
An arrangement of pairs is valid if for every index i where 1 <= i < pairs.length, we have endi-1 == starti.

Return any valid arrangement of pairs.

Note: The inputs will be generated such that there exists a valid arrangement of pairs

*/

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph  = new HashMap<>();
        Map<Integer, Integer>        degree = new HashMap<>();
        
        for (var pair : pairs){
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];
        for (int node : degree.keySet()){
            if (degree.get(node) == 1){
                start = node;
                break;
            }
        }

        List<Integer>  path  = new ArrayList<>();
        Stack<Integer> stack = new Stack<>(); 
        
        stack.push(start);
        while(!stack.isEmpty()){
            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) stack.push(graph.get(node).poll());
            else path.add(stack.pop());
        }
        Collections.reverse(path);
        int [][] ans = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++){
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }


        return ans;
    }
}

public class Valid_Arrangement_of_Pairs{
    public static void main(String[] args) {
        Solution s = new Solution();

        int[][] pairs1 = {{5,1}, {4,5}, {11,9}, {9,4}};
        int[][] pairs2 = {{1,3}, {3,2}, {2,1}};
        int[][] pairs3 = {{1,2}, {1,3}, {2,1}};

        System.out.println("\nWant : [[11,9],[9,4],[4,5],[5,1]]\nWas  : "   + Arrays.deepToString(s.validArrangement(pairs1)));
        System.out.println("\nWant : [[1,3],[3,2],[2,1]]\nWas  : "          + Arrays.deepToString(s.validArrangement(pairs2)));
        System.out.println("\nWant : [[1,2],[2,1],[1,3]]\nWas  : "          + Arrays.deepToString(s.validArrangement(pairs3)));


    }
}