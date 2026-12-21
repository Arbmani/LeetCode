/*

Given an integer array nums, handle multiple queries of the following types:

1.  Update the value of an element in nums.

2.  Calculate the sum of the elements of nums between indices left and right inclusive where left <= right.

*/


//  Implement the NumArray class:
class NumArray {
    private int [] nums;
    private int [] tree;

    private void add(int index, int delta){
        while (index < tree.length) {
            tree[index] += delta;
            index       += index & (-index);
        }
    }

    //  NumArray(int[] nums) Initializes the object with the integer array nums.
    public NumArray(int[] nums) {
        this.nums = nums;
        this.tree = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++){
            add(i + 1, nums[i]);
        }
    }
    
    //  void update(int index, int val) Updates the value of nums[index] to be val.
    public void update(int index, int val) {
        int diff    = val - nums[index];
        nums[index] = val;
        add(index + 1, diff);
    }
    
    private int prefixSum(int index){
        int sum = 0;
        while (index > 0){
            sum     += tree[index];
            index   -= index & (-index);
        }
        return sum;
    }

    //  int sumRange(int left, int right) Returns the sum of the elements of nums between 
    //  indices left and right inclusive (i.e. nums[left] + nums[left + 1] + ... + nums[right]).
    public int sumRange(int left, int right) {
        return prefixSum(right + 1) - prefixSum(left);
    }
}

public class Range_Sum_Query_Mutable {
    public static void main(String[] args) {
        int [] nums = {1, 3, 5};
        NumArray na = new NumArray(nums);

        System.out.println("\nWant : 9\nWas  : " + na.sumRange(0, 2));
        na.update(1, 2);
        System.out.println("\nWant : 8\nWas  : " + na.sumRange(0, 2));

    }
}