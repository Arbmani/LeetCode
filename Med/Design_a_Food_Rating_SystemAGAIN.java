import java.util.*;

/*

Design a food rating system that can do the following:

-   Modify the rating of a food item listed in the system.

-   Return the highest-rated food item for a type of cuisine in the system.

Note that a string x is lexicographically smaller than string y if x 
comes before y in dictionary order, that is, either x is a prefix of y, 
or if i is the first position such that x[i] != y[i], then x[i] comes 
before y[i] in alphabetic order.

*/

//  Implement the FoodRatings class:


class FoodRatings {
    private class FoodInfo {
        int    rateing; 
        String cuisine;

        FoodInfo(int rateing, String cuisine){
            this.rateing = rateing;
            this.cuisine = cuisine;
        }
    }

    private class Node {
        int     value;
        String  name;

        Node(int value, String name) {
            this.value = value;
            this.name  = name;
        }
    }
    private class MaxHeap {
        PriorityQueue<Node> heap = new PriorityQueue<>(
            (a, b) -> {
                int cmp = Integer.compare(b.value, a.value);
                if (cmp != 0) return cmp;
                return a.name.compareTo(b.name);
            });
    }



    HashMap<String, MaxHeap> maxHeapCusine; 
    HashMap<String, FoodInfo> foodToInfo;

    //  FoodRatings(String[] foods, String[] cuisines, int[] ratings) Initializes the system. 
    //  The food items are described by foods, cuisines and ratings, all of which have a length of n.
    //  -   foods[i] is the name of the ith food,
    //  -   cuisines[i] is the type of cuisine of the ith food, and
    //  -   ratings[i] is the initial rating of the ith food.
    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        this.maxHeapCusine = new HashMap<>();
        this.foodToInfo    = new HashMap<>();
        for (int i = 0; i < cuisines.length; i++){
            maxHeapCusine.computeIfAbsent(cuisines[i], k -> new MaxHeap()).heap.add(new Node(ratings[i], foods[i]));
            foodToInfo.put(foods[i], new FoodInfo(ratings[i], cuisines[i]));
        }


    }
    
    //  void changeRating(String food, int newRating) Changes the rating of the food item with the name food.
    public void changeRating(String food, int newRating) {
        FoodInfo info = foodToInfo.get(food);
        info.rateing  = newRating;
        maxHeapCusine.get(info.cuisine).heap.add(new Node(newRating, food));
    }
    
    //  String highestRated(String cuisine) Returns the name of the food item that has the 
    //  highest rating for the given type of cuisine. If there is a tie, 
    //  return the item with the lexicographically smaller name.
    public String highestRated(String cuisine) {
        PriorityQueue<Node> heap = maxHeapCusine.get(cuisine).heap;

        while (!heap.isEmpty()){
            Node top = heap.peek();
            if (foodToInfo.get(top.name).rateing == top.value) return top.name;
            heap.poll();
        }
        return "Error";
    }
}

public class Design_a_Food_Rating_SystemAGAIN {
    public static void main(String[] args) {

        String [] foods     = {"kimchi", "miso",        "sushi",    "moussaka", "ramen",    "bulgogi"};
        String [] cuisines  = {"korean", "japanese",    "japanese", "greek",    "japanese", "korean"};
        int    [] ratings   = {9,       12,             8,          15,         14,         7};

        FoodRatings FR = new FoodRatings(foods, cuisines, ratings);
        System.out.println("\nWant : kimchi\nWas  : " + FR.highestRated("korean"));
        System.out.println("\nWant : ramen\nWas  : " + FR.highestRated("japanese"));
        FR.changeRating("sushi",16);
        System.out.println("\nWant : sushi\nWas  : " + FR.highestRated("japanese"));
        FR.changeRating("ramen",16);
        System.out.println("\nWant : ramen\nWas  : " + FR.highestRated("japanese"));



    }
}