
/*

You are given a 0-indexed string hamsters where hamsters[i] is either:

-   'H' indicating that there is a hamster at index i, or

-   '.' indicating that index i is empty.

You will add some number of food buckets at the empty indices in order to feed the hamsters. 
A hamster can be fed if there is at least one food bucket to its left or to its right. 
More formally, a hamster at index i can be fed if you place a food bucket at index i - 1 and/or at index i + 1.

Return the minimum number of food buckets you should place at empty indices to feed all the hamsters or -1 if it is impossible to feed all of them.


*/

class SolutionMinimum_Number_of_Food_Buckets_to_Feed_the_Hamsters {
    public int minimumBuckets(String hamsters) {
        int ans = 0, n = hamsters.length();
        for (int i = 0; i < n; i++){
            if (hamsters.charAt(i) == '.') continue;
            if (i + 1 < n && hamsters.charAt(i + 1) == '.'){
                ans++;
                i = i + 2;
            } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') ans++;
            else return -1;
        }

        return ans;
    }
}

public class Minimum_Number_of_Food_Buckets_to_Feed_the_Hamsters {
    public static void main(String[] args) {
        SolutionMinimum_Number_of_Food_Buckets_to_Feed_the_Hamsters s = new SolutionMinimum_Number_of_Food_Buckets_to_Feed_the_Hamsters();

        System.out.println("\nWant : 2\nWas  : " + s.minimumBuckets("H..H"));
        System.out.println("\nWant : 1\nWas  : " + s.minimumBuckets(".H.H."));
        System.out.println("\nWant : -1\nWas  : " + s.minimumBuckets(".HHH."));

        System.out.println("\nWant : 3\nWas  : " + s.minimumBuckets(".HH.H.H.H.."));

    }    
}
