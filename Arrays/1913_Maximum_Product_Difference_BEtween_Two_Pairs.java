/*
1913. Maximum Product Difference Between Two Pairs

The product difference between two pairs (a, b) and (c, d) is defined as (a * b) - (c * d).
For example, the product difference between (5, 6) and (2, 7) is (5 * 6) - (2 * 7) = 16.
Given an integer array nums, choose four distinct indices w, x, y, and z such that the product difference between pairs (nums[w], nums[x]) and (nums[y], nums[z]) is maximized.
Return the maximum such product difference.

Example 1: Input: nums = [5,6,2,7,4] Output: 34
Explanation: We can choose indices 1 and 3 for the first pair (6, 7) and indices 2 and 4 for the second pair (2, 4).
The product difference is (6 * 7) - (2 * 4) = 34.

Difficulty : Easy
*/

class Solution {
    public int maxProductDifference(int[] nums) {
        

        // Arrays.sort(nums);

        // int y = nums[0];
        // int z = nums[1];
        // int w = nums[nums.length -1];
        // int x = nums[nums.length - 2];

        // int result = (x * w) - (y * z) ;

        // return result;

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        // Traditional for loop
        // for (int i = 0; i < nums.length; i++) {
        //     int num = nums[i];

        for (int num : nums) {

            // Find two largest elements
            if (num > max1) {
                max2 = max1;
                max1 = num;
            }
            else if (num > max2) {
                max2 = num;
            }

            // Find two smallest elements
            if (num < min1) {
                min2 = min1;
                min1 = num;
            }
            else if (num < min2) {
                min2 = num;
            }
        }

        return (max1 * max2) - (min1 * min2);

    }
}