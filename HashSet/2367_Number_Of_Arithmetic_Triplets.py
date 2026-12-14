"""
2367. Number of Arithmetic Triplets

You are given a 0-indexed, strictly increasing integer array nums and a positive integer diff. A triplet (i, j, k) is an arithmetic triplet if the following conditions are met:

i < j < k,
nums[j] - nums[i] == diff, and
nums[k] - nums[j] == diff.
Return the number of unique arithmetic triplets.

Example 1: Input: nums = [0,1,4,6,7,10], diff = 3 Output: 2
Explanation:
(1, 2, 4) is an arithmetic triplet because both 7 - 4 == 3 and 4 - 1 == 3.
(2, 4, 5) is an arithmetic triplet because both 10 - 7 == 3 and 7 - 4 == 3. 

Difficulty : Easy
"""

class Solution:
    def arithmeticTriplets(self, nums: list[int], diff: int) -> int:
        # seen = set()
        # count = 0

        # for i in range(len(nums)):
        #     seen.add(nums[i])

        # for i in range(len(nums)):

        #     if (nums[i] + diff in seen and
        #         nums[i] + 2 * diff in seen):

        #         count += 1

        # return count

        seen = set()
        count = 0

        for num in nums:
            seen.add(num)

        for num in nums:

            if (num + diff in seen and
                num + 2 * diff in seen):

                count += 1

        return count