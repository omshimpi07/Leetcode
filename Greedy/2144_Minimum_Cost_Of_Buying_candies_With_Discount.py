"""
2144. Minimum Cost of Buying Candies With Discount

A shop is selling candies at a discount. For every two candies sold, the shop gives a third candy for free.
The customer can choose any candy to take away for free as long as the cost of the chosen candy is less than or equal to the minimum cost of the two candies bought.
For example, if there are 4 candies with costs 1, 2, 3, and 4, and the customer buys candies with costs 2 and 3, they can take the candy with cost 1 for free, but not the candy with cost 4.
Given a 0-indexed integer array cost, where cost[i] denotes the cost of the ith candy, return the minimum cost of buying all the candies.

Example 1: Input: cost = [1,2,3] Output: 5
Explanation: We buy the candies with costs 2 and 3, and take the candy with cost 1 for free.
The total cost of buying all candies is 2 + 3 = 5. This is the only way we can buy the candies.
Note that we cannot buy candies with costs 1 and 3, and then take the candy with cost 2 for free.
The cost of the free candy has to be less than or equal to the minimum cost of the purchased candies.

Difficulty : Easy
"""

class Solution:
    def minimumCost(self, cost: list[int]) -> int:
        # cost.sort()

        # total = 0

        # for i in range(len(cost) - 1, -1, -3):

        #     total += cost[i]

        #     if i - 1 >= 0:
        #         total += cost[i - 1]

        # return total

        cost.sort()

        n = len(cost)
        total = 0

        i = n - 1

        # Process complete groups of 3
        while i >= 2:
            total += cost[i]
            total += cost[i - 1]

            i -= 3

        # Handle remaining 1 or 2 candies
        while i >= 0:
            total += cost[i]
            i -= 1

        return total