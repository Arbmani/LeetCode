import java.util.*;
/*

A car travels from a starting position to a destination which is target miles east of the starting position.

There are gas stations along the way. 
The gas stations are represented as an array stations where 
stations[i] = [positioni, fueli] indicates that the ith gas 
station is positioni miles east of the starting position and has fueli liters of gas.

The car starts with an infinite tank of gas, which initially 
has startFuel liters of fuel in it. It uses one liter of gas 
per one mile that it drives. When the car reaches a gas station, 
it may stop and refuel, transferring all the gas from the station into the car.

Return the minimum number of refueling stops the car must make in 
order to reach its destination. If it cannot reach the destination, return -1.

Note that if the car reaches a gas station with 0 fuel left, 
the car can still refuel there. If the car reaches the destination with 0 fuel left, it is still considered to have arrived.

*/

// We want to find Max fuel with Min stops 



class SolutionMinimum_Number_of_Refueling_Stops {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {

        int stops    = 0;
        int position = startFuel;
        int n = stations.length;

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        int i = 0;

        while(position < target){
            while(i < n && stations[i][0] <= position){
                maxHeap.add(stations[i][1]);
                i++;
            };
            if (maxHeap.isEmpty()) return -1;
            position += maxHeap.poll();
            stops    += 1;
        }
        return stops;
    }
}

public class Minimum_Number_of_Refueling_Stops {
    public static void main(String[] args) {
        SolutionMinimum_Number_of_Refueling_Stops s = new SolutionMinimum_Number_of_Refueling_Stops();
        int [][] stations1 = {};
        int [][] stations2 = {{10, 100}};
        int [][] stations3 = {{10, 60}, {20, 30}, {30, 30}, {60, 40}};

        System.out.println("\nWant : 0\nWas  : " + s.minRefuelStops(1, 1, stations1));
        System.out.println("\nWant : -1\nWas  : " + s.minRefuelStops(100, 1, stations2));
        System.out.println("\nWant : 2\nWas  : " + s.minRefuelStops(100, 10, stations3));

    }
}
