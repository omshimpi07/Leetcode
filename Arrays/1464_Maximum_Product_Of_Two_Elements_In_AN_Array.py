"""
1464. Maximum Product of Two Elements in an Array

You are given an array of integers nums.
Choose two different indices i and j of that array.
Return the maximum value of (nums[i] - 1) * (nums[j] - 1).

Example 1: Input: nums = [3,4,5,2] Output: 12 
Explanation: If you choose the indices i=1 and j=2 (indexed from 0), you will get the maximum value, that is, (nums[1]-1)*(nums[2]-1) = (4-1)*(5-1) = 3*4 = 12. 

Difficulty : Easy
"""

class Solution:
    def maxProduct(self, nums: list[int]) -> int:
        largest = float('-inf')
        second = float('-inf')

        for i in range(len(nums)):

            if nums[i] > largest:
                second = largest
                largest = nums[i]

            elif nums[i] > second:
                second = nums[i]

        total = (largest - 1) * (second - 1)

        return total