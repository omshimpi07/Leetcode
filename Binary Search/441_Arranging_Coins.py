"""
441. Arranging Coins

You have n coins and you want to build a staircase with these coins. The staircase consists of k rows where the ith row has exactly i coins. The last row of the staircase may be incomplete.
Given the integer n, return the number of complete rows of the staircase you will build.

Example 1: Input: n = 5 Output: 2
Explanation: Because the 3rd row is incomplete, we return 2.

Difficulty : Easy
"""

class Solution:
    def arrangeCoins(self, n: int) -> int:
        # row = 1

        # while n >= row:

        #     n -= row
        #     row += 1

        # return row - 1

        left = 1
        right = n

        while left <= right:

            mid = left + (right - left) // 2

            coins = mid * (mid + 1) // 2

            if coins == n:
                return mid

            elif coins < n:
                left = mid + 1

            else:
                right = mid - 1

        return right