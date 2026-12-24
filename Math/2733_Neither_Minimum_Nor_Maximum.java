/*
2733. Neither Minimum nor Maximum

Given an integer array nums containing distinct positive integers, find and return any number from the array that is neither the minimum nor the maximum value in the array, or -1 if there is no such number.
Return the selected integer.

Example 1: Input: nums = [3,2,1,4] Output: 2
Explanation: In this example, the minimum value is 1 and the maximum value is 4. Therefore, either 2 or 3 can be valid answers.

Difficulty : Easy
*/

class Solution {
    public int findNonMinOrMax(int[] nums) {
        
        // if (nums.length < 3) {
        //     return -1;
        // }

        // int min = Integer.MAX_VALUE;
        // int max = Integer.MIN_VALUE;

        // // Traditional for loop
        // // for (int i = 0; i < nums.length; i++) {
        // //     int num = nums[i];

        // for (int num : nums) {
        //     min = Math.min(min, num);
        //     max = Math.max(max, num);
        // }

        // // Traditional for loop
        // // for (int i = 0; i < nums.length; i++) {
        // //     int num = nums[i];

        // for (int num : nums) {

        //     if (num != min && num != max) {
        //         return num;
        //     }
        // }

        // return -1;

        if (nums.length < 3) {
            return -1;
        }

        int a = nums[0];
        int b = nums[1];
        int c = nums[2];

        int min = Math.min(a, Math.min(b, c));
        int max = Math.max(a, Math.max(b, c));

        return a + b + c - min - max;



    }
}