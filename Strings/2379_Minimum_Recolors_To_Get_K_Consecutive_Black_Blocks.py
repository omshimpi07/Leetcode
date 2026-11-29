"""
2379. Minimum Recolors to Get K Consecutive Black Blocks

You are given a 0-indexed string blocks of length n, where blocks[i] is either 'W' or 'B', representing the color of the ith block. The characters 'W' and 'B' denote the colors white and black, respectively.
You are also given an integer k, which is the desired number of consecutive black blocks.
In one operation, you can recolor a white block such that it becomes a black block.
Return the minimum number of operations needed such that there is at least one occurrence of k consecutive black blocks.

Example 1 Input: blocks = "WBBWWBBWBW", k = 7 Output: 3
Explanation: One way to achieve 7 consecutive black blocks is to recolor the 0th, 3rd, and 4th blocks
so that blocks = "BBBBBBBWBW". 
It can be shown that there is no way to achieve 7 consecutive black blocks in less than 3 operations.
Therefore, we return 3.

Difficulty: Easy
"""

class Solution:
    def minimumRecolors(self, blocks: str, k: int) -> int:
        # min_count = k

        # for i in range(len(blocks) - k + 1):

        #     count = 0

        #     for j in range(i, i + k):

        #         if blocks[j] == 'W':
        #             count += 1

        #     min_count = min(min_count, count)

        # return min_count

        count = 0

        for i in range(k):

            if blocks[i] == 'W':
                count += 1

        min_count = count

        for i in range(k, len(blocks)):

            if blocks[i] == 'W':
                count += 1

            if blocks[i - k] == 'W':
                count -= 1

            min_count = min(min_count, count)

        return min_count