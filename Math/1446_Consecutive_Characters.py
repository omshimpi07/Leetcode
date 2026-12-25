"""
1446. Consecutive Characters

The power of the string is the maximum length of a non-empty substring that contains only one unique character.
Given a string s, return the power of s.

Example 1: Input: s = "leetcode" Output: 2
Explanation: The substring "ee" is of length 2 with the character 'e' only.
Example 2: Input: s = "abbcccddddeeeeedcba"Output: 5
Explanation: The substring "eeeee" is of length 5 with the character 'e' only.

difficulty : Easy
"""

class Solution:
    def maxPower(self, s: str) -> int:
        # count = 1
        # max_len = 1

        # for i in range(1, len(s)):

        #     if s[i] == s[i - 1]:
        #         count += 1
        #     else:
        #         count = 1

        #     max_len = max(max_len, count)

        # return max_len

        left = 0
        max_len = 1

        for right in range(1, len(s)):

            if s[right] != s[right - 1]:
                left = right

            max_len = max(max_len, right - left + 1)

        return max_len