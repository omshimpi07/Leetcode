/*
2441. Largest Positive Integer That Exists With Its Negative

Given an integer array nums that does not contain any zeros, find the largest positive integer k such that -k also exists in the array.
Return the positive integer k. If there is no such integer, return -1.

Example 1: Input: nums = [-1,2,-3,3] Output: 3
Explanation: 3 is the only valid k we can find in the array.

Difficulty : Easy
*/

class Solution {
    public int findMaxK(int[] nums) {
        
        // int max = -1;

        // for (int i = 0; i < nums.length; i++) {

        //     if (nums[i] > 0) {

        //         for (int j = 0; j < nums.length; j++) {

        //             if (nums[j] == -nums[i]) {
        //                 max = Math.max(max, nums[i]);
        //             }
        //         }
        //     }
        // }

        // return max;

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int max = -1;

        for (int num : nums) {

            if (num > 0 && set.contains(-num)) {
                max = Math.max(max, num);
            }
        }

        return max;
    }
}