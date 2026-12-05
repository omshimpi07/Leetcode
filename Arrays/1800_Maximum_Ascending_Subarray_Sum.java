/*
1800. Maximum Ascending Subarray Sum

Given an array of positive integers nums, return the maximum possible sum of an strictly increasing subarray in nums.
A subarray is defined as a contiguous sequence of numbers in an array.

Example 1: Input: nums = [10,20,30,5,10,50] Output: 65
Explanation: [5,10,50] is the ascending subarray with the maximum sum of 65.

Difficulty : Easy
*/

class Solution {
    public int maxAscendingSum(int[] nums) {
        

        int max = nums[0];
        int sum = nums[0];

        for(int i = 1; i< nums.length ; i++){


            if(nums[i] > nums[i- 1]){
                sum += nums[i];
            }
            else{
                sum = nums[i];
            }

            if(sum > max){
                max = Math.max(max , sum);
            }
        }

        return max;


    }
}