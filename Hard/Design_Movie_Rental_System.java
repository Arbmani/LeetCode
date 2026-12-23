import java.util.*;

/*

You have a movie renting company consisting of n shops. 
You want to implement a renting system that supports searching for, booking, 
and returning movies. The system should also support generating a report of the currently rented movies.

Each movie is given as a 2D integer array entries where 
entries[i] = [shopi, moviei, pricei] indicates that there is a copy of movie 
moviei at shop shopi with a rental price of pricei. Each shop carries at 
most one copy of a movie moviei.

The system should support the following functions:

-   Search: Finds the cheapest 5 shops that have an unrented copy of a given movie. 
    The shops should be sorted by price in ascending order, and in case of a tie, 
    the one with the smaller shopi should appear first. If there are less than 5 
    matching shops, then all of them should be returned. If no shop has an unrented copy, 
    then an empty list should be returned.

-   Rent: Rents an unrented copy of a given movie from a given shop.

-   Drop: Drops off a previously rented copy of a given movie at a given shop.

-   Report: Returns the cheapest 5 rented movies (possibly of the same movie ID) 
    as a 2D list res where res[j] = [shopj, moviej] describes that the jth cheapest 
    rented movie moviej was rented from the shop shopj. The movies in res should be 
    sorted by price in ascending order, and in case of a tie, the one with the 
    smaller shopj should appear first, and if there is still tie, the one with 
    the smaller moviej should appear first. If there are fewer than 5 rented 
    movies, then all of them should be returned. If no movies are currently 
    being rented, then an empty list should be returned.


Note: The test cases will be generated such that rent will only be called if 
the shop has an unrented copy of the movie, and drop will only be called 
if the shop had previously rented out the movie.
*/


//  Implement the MovieRentingSystem class:

class MovieRentingSystem {
    private static final class Copy implements Comparable<Copy> {
        final int shop,     movie,      price;
        boolean   isRented, inUnrented, inRented;
        Copy(int shop, int movie, int price) {
            this.shop  = shop;
            this.movie = movie;
            this.price = price;
        }

        public int compareTo(Copy object){
            if (price != object.price) return Integer.compare(price, object.price);
            if (shop  != object.shop)  return Integer.compare(shop, object.shop);
            return Integer.compare(movie, object.movie);
        }
    }

    private static long key(int shop, int movie){
        return shop * 1_000_003L + movie;
    }

    private final Map<Long, Copy>                   copies;
    private final Map<Integer, PriorityQueue<Copy>> unrented;
    private final PriorityQueue<Copy>               rented;

    public MovieRentingSystem(int n, int[][] entries) {
        copies   = new HashMap<>(entries.length * 2);
        unrented = new HashMap<>();
        rented   = new PriorityQueue<>();
        
        Map<Integer, List<Copy>> byMovie = new HashMap<>();
        for (int [] entry : entries){
            Copy c = new Copy(entry[0], entry[1], entry[2]);
            c.inUnrented = true;
            copies.put(key(entry[0], entry[1]), c);
            byMovie.computeIfAbsent(entry[1], k -> new ArrayList<>()).add(c);
        }
        byMovie.forEach((movie, list) -> unrented.put(movie, new PriorityQueue<>(list)));
    }
    
    public List<Integer> search(int movie) {
        List<Integer> res = new ArrayList<>(5);
        PriorityQueue<Copy> heap = unrented.get(movie);
        if (heap == null) return res;
        Copy[] top = new Copy[5];
        int k = 0;
        while (k < 5 && !heap.isEmpty()){
            Copy c = heap.poll();
            if (c.isRented) c.inUnrented = false;
            else            top[k++] = c;
        }
        for (int i = 0; i < k; i++){
            heap.add(top[i]);
            res.add(top[i].shop);
        }
        return res;
    }
    
    public void rent(int shop, int movie) {
        Copy c      = copies.get(key(shop, movie));
        c.isRented  = true;
        if (!c.inRented) {
            c.inRented = true;
            rented.add(c);
        }
    }
    
    public void drop(int shop, int movie) {
        Copy c      = copies.get(key(shop, movie));
        c.isRented  = false;
        if (!c.inUnrented){
            c.inUnrented = true;
            unrented.get(movie).add(c);
        }
    }
    
    public List<List<Integer>> report() {
        List<List<Integer>> res = new ArrayList<>(5);
        Copy[]              top = new Copy[5];
        int k = 0;
        while (k < 5 && !rented.isEmpty()) {
            Copy c = rented.poll();
            if (!c.isRented) c.inRented = false;
            else             top[k++]   = c;
        }
        for (int i = 0; i < k; i++){
            rented.add(top[i]);
            res.add(List.of(top[i].shop, top[i].movie));
        }
        return res;
    }
}


class MovieRentingSystem_SLOWAF {
    private class Pair {
        int shop;
        int movie;

        Pair(int shop, int movie){
            this.shop  = shop;
            this.movie = movie;
        }
        @Override
        public boolean equals(Object obj) {
            if (this == obj)            return true;
            if (!(obj instanceof Pair)) return false;
            Pair other = (Pair) obj;
            return this.shop == other.shop && this.movie == other.movie;
        }
        @Override
        public int hashCode() {
            return Objects.hash(shop, movie);
        }
    }

    private class Node {
        int shop;
        int movie;
        int price;
        Node(int shop, int movie, int price){
            this.shop   = shop;
            this.movie  = movie;
            this.price  = price;
        }
    }

    private class MinHeap {
        PriorityQueue<Node> heap = new PriorityQueue<>(
            (a, b) -> {
                int cmp = Integer.compare(a.price, b.price);
                if (cmp != 0) return cmp;
                cmp     = Integer.compare(a.shop, b.shop);
                if (cmp != 0) return cmp;
                return Integer.compare(a.movie, b.movie);
            });
    }

    HashMap<Pair,    Node>    infoToNode;
    HashMap<Node,    Boolean> isRented;
    HashMap<Integer, MinHeap> unrented;
    MinHeap                   rented;
    
    
    // Search -> Get(Movie) -> Shop (HashMap)

    // Rent  -> Delete the Movie from the Shop
    // Drop  -> Adds   the Movie to   the Shop


    //  MovieRentingSystem(int n, int[][] entries) Initializes the MovieRentingSystem 
    //  object with n shops and the movies in entries.
    public MovieRentingSystem_SLOWAF(int n, int[][] entries) {
        infoToNode  = new HashMap<>();
        isRented    = new HashMap<>();
        unrented    = new HashMap<>();
        rented      = new MinHeap();

        for (int [] entry : entries){
            Node info = new Node(entry[0], entry[1], entry[2]);
            unrented.computeIfAbsent(entry[1], k -> new MinHeap()).heap.add(info);
            isRented.put(info, false);
            infoToNode.put(new Pair(entry[0], entry[1]), info);
        }
    }
    
    //  List<Integer> search(int movie) Returns a list of shops that have an unrented 
    //  copy of the given movie as described above.
    public List<Integer> search(int movie) {
        List<Node>    ans   = new ArrayList<>();
        List<Integer> res   = new ArrayList<>();
        MinHeap       top5  = unrented.get(movie);

        if (top5 == null) return res;
        while(ans.size() < 5 && !top5.heap.isEmpty()){
            Node curr = top5.heap.poll();
            if  (!isRented.get(curr) && 
                ((ans.isEmpty() || ans.get(ans.size() - 1) != curr))) ans.add(curr);
            
        }
        for (int i = 0; i < ans.size(); i++){
            top5.heap.add(ans.get(i));
            res.add(ans.get(i).shop);
        }

        return res;
    }
    
    //  void rent(int shop, int movie) Rents the given movie from the given shop.
    public void rent(int shop, int movie) {
        Node curr = infoToNode.get(new Pair(shop, movie));
        isRented.put(curr, true);
        rented.heap.add(curr);
    }
    
    //  void drop(int shop, int movie) Drops off a previously rented movie at the given shop.
    public void drop(int shop, int movie) {
        Node curr = infoToNode.get(new Pair(shop, movie));
        isRented.put(curr, false);
        unrented.get(movie).heap.add(curr);
    }
    
    //  List<List<Integer>> report() Returns a list of cheapest rented movies as described above.
    public List<List<Integer>> report() {
        List<Node>          ans = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();

        while(ans.size() < 5 && !rented.heap.isEmpty()){
            Node curr = rented.heap.poll();
            if (isRented.get(curr) && 
                ((ans.isEmpty() || ans.get(ans.size() - 1) != curr))) ans.add(curr);
        }

        for (int i = 0; i < ans.size(); i++){
            rented.heap.add(ans.get(i));

            res.add(List.of(ans.get(i).shop, ans.get(i).movie));
        }

        return res;
    }
}




public class Design_Movie_Rental_System {
    public static void main(String[] args) {
        int [][] entries = {{0, 1, 5}, {0, 2, 6}, {0, 3, 7}, {1, 1, 4}, {1, 2, 7}, {2, 1, 5}};
        MovieRentingSystem mrs = new MovieRentingSystem(3, entries);
        System.out.println("\nWant : [1, 0, 2]\nWas  : " + mrs.search(1));
        mrs.rent(0, 1);
        mrs.rent(1, 2);
        System.out.println("\nWant : [[0, 1], [1, 2]]\nWas  : " + mrs.report());
        mrs.drop(1, 2);
        System.out.println("\nWant : [0, 1]\nWas  : " + mrs.search(2));
    }
    
}
