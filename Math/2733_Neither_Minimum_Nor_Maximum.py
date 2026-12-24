"""
2733. Neither Minimum nor Maximum

Given an integer array nums containing distinct positive integers, find and return any number from the array that is neither the minimum nor the maximum value in the array, or -1 if there is no such number.
Return the selected integer.

Example 1: Input: nums = [3,2,1,4] Output: 2
Explanation: In this example, the minimum value is 1 and the maximum value is 4. Therefore, either 2 or 3 can be valid answers.

Difficulty : Easy
"""


class Solution:
    def findNonMinOrMax(self, nums: List[int]) -> int:
        # if len(nums) < 3:
        #     return -1

        # min_num = float('inf')
        # max_num = float('-inf')

        # # Traditional indexed for loop
        # # for i in range(len(nums)):
        # #     num = nums[i]

        # for num in nums:

        #     min_num = min(min_num, num)
        #     max_num = max(max_num, num)

        # # Traditional indexed for loop
        # # for i in range(len(nums)):
        # #     num = nums[i]

        # for num in nums:

        #     if num != min_num and num != max_num:
        #         return num

        # return -1

        if len(nums) < 3:
            return -1

        a = nums[0]
        b = nums[1]
        c = nums[2]

        min_num = min(a, min(b, c))
        max_num = max(a, max(b, c))

        return a + b + c - min_num - max_num