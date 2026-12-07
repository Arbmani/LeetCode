import java.util.*;

/*

There are n items each belonging to zero or one of m groups where group[i] 
is the group that the i-th item belongs to and it's equal to -1 if the i-th 
item belongs to no group. The items and the groups are zero indexed. 
A group can have no item belonging to it.

Return a sorted list of the items such that:

-   The items that belong to the same group are next to each other in the sorted list.

-   There are some relations between these items where beforeItems[i] is a list 
    containing all the items that should come before the i-th item in the sorted array (to the left of the i-th item).

Return any solution if there is more than one solution and return an empty list if there is no solution.


*/




class SolutionSort_Items_by_Group_Respecting_Dependencies {
    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree, List<Integer> nodes){
        
        Queue<Integer> que = new LinkedList<>();
        List <Integer> ans = new ArrayList<>();
        
        for (int node : nodes) if (indegree[node] == 0) que.offer(node);
        while(!que.isEmpty()){
            int node = que.poll();
            ans.add(node);
            for (int neighbor : graph.get(node)){
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) que.offer(neighbor);
            }
        }
        if (ans.size() != nodes.size()) return new ArrayList<>();
        return ans;
    }


    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int groupCount = m;
        for (int i = 0; i < n; i++){
            if (group[i] == -1) group[i] = groupCount++;
        }
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGrap = new ArrayList<>();

        for (int i = 0; i < n; i++)          itemGraph.add(new ArrayList<>());
        for (int i = 0; i < groupCount; i++) groupGrap.add(new ArrayList<>());

        int [] itemIndegree  = new int[n];
        int [] groupIndegree = new int[groupCount];
        
        for (int i = 0; i < n; i++){
            for (int before : beforeItems.get(i)){
                if (group[before] != group[i]){
                    groupGrap.get(group[before]).add(group[i]);
                    groupIndegree[group[i]]++;
                } else{
                    itemGraph.get(before).add(i);
                    itemIndegree[i]++;
                }
            }
        }

        List<Integer>       groupNodes = new ArrayList<>();
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < groupCount; i++){
            groupNodes.add(i);
            groupItems.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++){
            groupItems.get(group[i]).add(i);
        }
        List<Integer> sortedGroups = topologicalSort(groupGrap, groupIndegree, groupNodes);
        if (sortedGroups.size() != groupCount) return new int[]{};

        int[] answer = new int[n];
        int index    = 0;

        for (int curGroup : sortedGroups){
            List<Integer> sortedItems = topologicalSort(itemGraph, itemIndegree, groupItems.get(curGroup));
            if (sortedItems.size() != groupItems.get(curGroup).size()) return new int[]{};
            for (int item : sortedItems) answer[index++] = item;
        }

        return answer;
    }
}

public class Sort_Items_by_Group_Respecting_Dependencies{
    public static void main(String[] args) {
        int[] group1 = {-1,-1,1,0,0,1,0,-1};
        int[] group2 = {-1,-1,1,0,0,1,0,-1};

        List<List<Integer>> beforeItems1 = new ArrayList<>(List.of(List.of(), List.of(6),List.of(5),List.of(6),List.of(3, 6), List.of(),List.of(),List.of()));
        List<List<Integer>> beforeItems2 = new ArrayList<>(List.of(List.of(), List.of(6),List.of(5),List.of(6),List.of(3), List.of(),List.of(4),List.of()));
        SolutionSort_Items_by_Group_Respecting_Dependencies s = new SolutionSort_Items_by_Group_Respecting_Dependencies();
        System.out.println("\nWant : [6,3,4,1,5,2,0,7]\nWas  : " + Arrays.toString(s.sortItems(8, 2, group1, beforeItems1)));
        System.out.println("\nWant : []\nWas  : " + Arrays.toString(s.sortItems(8, 2, group2, beforeItems2)));
    }
}