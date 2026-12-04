"""
3884. First Matching Character From Both Ends

You are given a string s of length n consisting of lowercase English letters.
Return the smallest index i such that s[i] == s[n - i - 1].
If no such index exists, return -1.

Example 1: Input: s = "abcacbd" Output: 1
Explanation: At index i = 1, s[1] and s[5] are both 'b'. No smaller index satisfies the condition, so the answer is 1.

Difficulty : Easy
"""

class Solution:
    def firstMatchingIndex(self, s: str) -> int:
        left = 0
        right = len(s) - 1

        while left <= right:

            if s[left] == s[right]:
                return left

            left += 1
            right -= 1

        return -1  