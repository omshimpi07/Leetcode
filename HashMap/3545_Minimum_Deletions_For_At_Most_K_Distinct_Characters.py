"""
3545. Minimum Deletions for At Most K Distinct Characters

You are given a string s consisting of lowercase English letters, and an integer k.
Your task is to delete some (possibly none) of the characters in the string so that the number of distinct characters in the resulting string is at most k.
Return the minimum number of deletions required to achieve this.

Example 1: Input: s = "abc", k = 2 Output: 1
Explanation:
s has three distinct characters: 'a', 'b' and 'c', each with a frequency of 1.
Since we can have at most k = 2 distinct characters, remove all occurrences of any one character from the string.
For example, removing all occurrences of 'c' results in at most k distinct characters. Thus, the answer is 1.

Difficulty : Easy
"""

class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        # freq_map = {}

        # for i in range(len(s)):

        #     ch = s[i]

        #     freq_map[ch] = freq_map.get(ch, 0) + 1

        # if len(freq_map) <= k:
        #     return 0

        # freq_list = list(freq_map.values())

        # freq_list.sort()

        # remove = len(freq_map) - k
        # count = 0

        # for i in range(remove):
        #     count += freq_list[i]

        # return count

        freq = [0] * 26

        for i in range(len(s)):

            freq[ord(s[i]) - ord('a')] += 1

        freq.sort()

        count = 0

        for i in range(26 - k):

            count += freq[i]

        return count