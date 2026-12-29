"""
2441. Largest Positive Integer That Exists With Its Negative

Given an integer array nums that does not contain any zeros, find the largest positive integer k such that -k also exists in the array.
Return the positive integer k. If there is no such integer, return -1.

Example 1: Input: nums = [-1,2,-3,3] Output: 3
Explanation: 3 is the only valid k we can find in the array.

Difficulty : Easy
"""

class Solution:
    def findMaxK(self, nums: list[int]) -> int:
        # seen = set()

        # for num in nums:
        #     seen.add(num)

        # largest = -1

        # for num in nums:
        #     if num > 0 and -num in seen:
        #         largest = max(largest, num)

        # return largest

        largest = -1

        for i in range(len(nums)):

            if nums[i] > 0:

                for j in range(len(nums)):

                    if nums[j] == -nums[i]:
                        largest = max(largest, nums[i])

        return largest