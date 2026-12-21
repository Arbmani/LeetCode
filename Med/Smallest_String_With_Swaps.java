import java.util.*;

/*

You are given a string s, and an array of pairs of indices in the string pairs 
where pairs[i] = [a, b] indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given pairs any number of times.

Return the lexicographically smallest string that s can be changed to after using the swaps.

*/

class UnionFind {
    int [] rank;
    int [] parent;


    UnionFind(int nodes){
        rank    = new int[nodes];
        parent  = new int[nodes];
        for (int i = 0; i < nodes; i++){
            rank[i]     = 1;
            parent[i]   = i;
        }
    }

    int find(int node){
        if (node != parent[node]) parent[node] = find(parent[node]);
        return parent[node];
    }

    void unite(int Anode, int Bnode){
        int Aroot = find(Anode);
        int Broot = find(Bnode);
        if (Aroot == Broot) return;
        if (rank[Aroot] < rank[Broot]){
            int temp = Aroot;
            Aroot    = Broot;
            Broot    = temp;
        }

        rank[Aroot]  += rank[Broot];
        parent[Broot] = Aroot;
    }


}


class SolutionSmallest_String_With_Swaps {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n           = s.length();
        UnionFind uf    = new UnionFind(n);
    
        for (var edge : pairs){
            uf.unite(edge.get(0), edge.get(1));
        }

        HashMap<Integer, List<Integer>> components = new HashMap<>();
        for (int i = 0; i < n; i++){
            int Iroot = uf.find(i);
            components.computeIfAbsent(Iroot, k -> new ArrayList<>()).add(i);
        }
        StringBuilder sb = new StringBuilder(s);
        for (var component : components.values()){
            List<Character> chars = new ArrayList<>();

            for (int index : component) chars.add(s.charAt(index));
            Collections.sort(chars);

            for (int i = 0; i < component.size(); i++){
                sb.setCharAt(component.get(i), chars.get(i));
            }

        }
        s = sb.toString();


        return s;
    }
}

public class Smallest_String_With_Swaps{
    public static void main(String[] args) {
        List<List<Integer>> pairs1 = new ArrayList<>(List.of(List.of(0,3), List.of(1,2)));
        List<List<Integer>> pairs2 = new ArrayList<>(List.of(List.of(0,3), List.of(1,2), List.of(0,2)));
        List<List<Integer>> pairs3 = new ArrayList<>(List.of(List.of(0,1), List.of(1,2)));

        SolutionSmallest_String_With_Swaps s = new SolutionSmallest_String_With_Swaps();

        System.out.println("\nWant : bacd\nWas  : " + s.smallestStringWithSwaps("dcab", pairs1));
        System.out.println("\nWant : abcd\nWas  : " + s.smallestStringWithSwaps("dcab", pairs2));
        System.out.println("\nWant : abc\nWas  : " + s.smallestStringWithSwaps( "cba", pairs3));



    }
}