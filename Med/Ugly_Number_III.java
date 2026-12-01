
/*

An ugly number is a positive integer that is divisible by a, b, or c.

Given four integers n, a, b, and c, return the nth ugly number.


*/

class SolutionUgly_Number_III {
    private long gcd(long a, long b){
        while (b != 0){
            long temp   = b;
            b           = a % b;
            a           = temp;
        }
        return a;
    }
    private long lcm(long a, long b){
        return a / gcd(a, b) * b;
    }





    public int nthUglyNumber(int n, int a, int b, int c) {
        long low  = 1;
        long high = (long) n * Math.min(a, Math.min(b ,c));

        long ab   = lcm(a, b);
        long ac   = lcm(a, c);
        long bc   = lcm(b, c);
        long abc  = lcm(ab, c);

        while (low < high) {
            long mid   = low + (high - low) / 2;
            long count = ((mid / a) + (mid / b) + (mid / c)) - ((mid / ab) + (mid / ac) + (mid / bc)) + (mid / abc);
            if (count >= n) high = mid;
            else            low  = mid + 1;  
        }
        return (int) low;
    }
}

public class Ugly_Number_III{
    public static void main(String[] args) {
        SolutionUgly_Number_III s = new SolutionUgly_Number_III();

        System.out.println("\nWant : 4\nWas  : " + s.nthUglyNumber(3, 2, 3, 5));
        System.out.println("\nWant : 6\nWas  : " + s.nthUglyNumber(4, 2, 3, 4));
        System.out.println("\nWant : 10\nWas  : " + s.nthUglyNumber(5, 2, 11, 13));

    }
}