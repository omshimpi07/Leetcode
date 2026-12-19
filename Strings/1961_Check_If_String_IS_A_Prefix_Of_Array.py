"""
1961. Check If String Is a Prefix of Array

Given a string s and an array of strings words, determine whether s is a prefix string of words.
A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some positive k no larger than words.length.
Return true if s is a prefix string of words, or false otherwise.

Example 1: Input: s = "iloveleetcode", words = ["i","love","leetcode","apples"] Output: true
Explanation:s can be made by concatenating "i", "love", and "leetcode" together.

Difficulty : Easy
"""

class Solution:
    def isPrefixString(self, s: str, words: list[str]) -> bool:
        # sb = []

        # for word in words:

        #     sb.append(word)

        #     if "".join(sb) == s:
        #         return True

        #     if not s.startswith("".join(sb)):
        #         return False

        # return False

        index = 0

        # Traditional indexed for loop
        # for i in range(len(words)):
        #     word = words[i]

        for word in words:

            if not s.startswith(word, index):
                return False

            index += len(word)

            if index == len(s):
                return True

        return False