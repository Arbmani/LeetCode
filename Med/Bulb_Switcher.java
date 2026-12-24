/*

There are n bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.

On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). 
For the ith round, you toggle every i bulb. For the nth round, you only toggle the last bulb.

Return the number of bulbs that are on after n rounds.

*/

class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}

public class Bulb_Switcher{
    public static void main(String[] args) {
        Solution s = new Solution();

        System.out.println("\nWant : 1\nWas  : " + s.bulbSwitch(3));
        System.out.println("\nWant : 0\nWas  : " + s.bulbSwitch(0));
        System.out.println("\nWant : 1\nWas  : " + s.bulbSwitch(1));
        System.out.println("\nWant : 3\nWas  : " + s.bulbSwitch(9));
        System.out.println("\nWant : 3\nWas  : " + s.bulbSwitch(10));

    }
}