import java.util.*;

/*

We have n jobs, where every job is scheduled to be done 
from startTime[i] to endTime[i], obtaining a profit of profit[i].

You're given the startTime, endTime and profit arrays, 
return the maximum profit you can take such that there 
are no two jobs in the subset with overlapping time range.

If you choose a job that ends at time X you will be able 
to start another job that starts at time X.

*/


// Find the max profit at start time (i)

class SolutionMaximum_Profit_in_Job_Scheduling {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;

        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) indices[i] = i;
        Arrays.sort(indices, Comparator.comparingInt((Integer i) -> endTime[i]).thenComparingInt(i -> startTime[i]));

        int[] sortEnd    = new int[n];
        int[] sortStart  = new int[n];
        int[] sortProfit = new int[n];
        for (int i = 0; i < n; i++){
            sortStart[i]  = startTime[indices[i]];
            sortEnd[i]    = endTime[indices[i]];
            sortProfit[i] = profit[indices[i]]; 
        }


        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++){
            int start = sortStart[i - 1];
            int prev  = 0;

            for (int j = i - 2; j >= 0; j--){
                if (sortEnd[j] <= start){
                    prev = j + 1;
                    break;
                }
            }

            dp[i] = Math.max(dp[i - 1], dp[prev] + sortProfit[i - 1]);

        }




        return dp[n];
    }
}

public class Maximum_Profit_in_Job_Scheduling {
    public static void main(String[] args) {
        SolutionMaximum_Profit_in_Job_Scheduling s = new SolutionMaximum_Profit_in_Job_Scheduling();

        int[] startTime1    = {1,2,3,3};
        int[] endTime1      = {3,4,5,6};
        int[] profit1       = {50,10,40,70};

        int[] startTime2    = {1,2,3,4,6};
        int[] endTime2      = {3,5,10,6,9};
        int[] profit2       = {20,20,100,70,60};

        int[] startTime3    = {1,1,1};
        int[] endTime3      = {2,3,4};
        int[] profit3       = {5,6,4};


        System.out.println("\nWant : 120\nWas  : " + s.jobScheduling(startTime1, endTime1, profit1));
        System.out.println("\nWant : 150\nWas  : " + s.jobScheduling(startTime2, endTime2, profit2));
        System.out.println("\nWant : 6\nWas  : " + s.jobScheduling(startTime3, endTime3, profit3));

    }
}
