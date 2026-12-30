"""
2351. First Letter to Appear Twice

Given a string s consisting of lowercase English letters, return the first letter to appear twice.
Note: A letter a appears twice before another letter b if the second occurrence of a is before the second occurrence of b.
s will contain at least one letter that appears twice.
 
Example 1: Input: s = "abccbaacz" Output: "c"
Explanation:
The letter 'a' appears on the indexes 0, 5 and 6.
The letter 'b' appears on the indexes 1 and 4.
The letter 'c' appears on the indexes 2, 3 and 7.
The letter 'z' appears on the index 8.
The letter 'c' is the first letter to appear twice, because out of all the letters the index of its second occurrence is the smallest.

Difficulty : Easy
"""

class Solution:
    def repeatedCharacter(self, s: str) -> str:
        # seen = [False] * 26

        # for ch in s:

        #     index = ord(ch) - ord('a')

        #     if seen[index]:
        #         return ch

        #     seen[index] = True

        # return ' '

        seen = set()

        for ch in s:

            if ch in seen:
                return ch

            seen.add(ch)

        return ' '