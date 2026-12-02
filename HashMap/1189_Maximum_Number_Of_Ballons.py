"""
1189. Maximum Number of Balloons

Given a string text, you want to use the characters of text to form as many instances of the word "balloon" as possible.
You can use each character in text at most once. Return the maximum number of instances that can be formed.

Example 1 : Input: text = "nlaebolko" Output: 1

Difficulty : Easy
"""
class Solution:
    def maxNumberOfBalloons(self, text: str) -> int:
        freq_map = {}

        for i in range(len(text)):

            ch = text[i]

            freq_map[ch] = freq_map.get(ch, 0) + 1

        b = freq_map.get('b', 0)
        a = freq_map.get('a', 0)
        l = freq_map.get('l', 0) // 2
        o = freq_map.get('o', 0) // 2
        n = freq_map.get('n', 0)

        return min(b, a, l, o, n)
        # freq = [0] * 26

        # for i in range(len(text)):
        #     freq[ord(text[i]) - ord('a')] += 1

        # b = freq[ord('b') - ord('a')]
        # a = freq[ord('a') - ord('a')]
        # l = freq[ord('l') - ord('a')] // 2
        # o = freq[ord('o') - ord('a')] // 2
        # n = freq[ord('n') - ord('a')]

        # return min(b, a, l, o, n)

        # b = a = l = o = n = 0

        # for i in range(len(text)):

        #     ch = text[i]

        #     if ch == 'b':
        #         b += 1
        #     elif ch == 'a':
        #         a += 1
        #     elif ch == 'l':
        #         l += 1
        #     elif ch == 'o':
        #         o += 1
        #     elif ch == 'n':
        #         n += 1

        # l //= 2
        # o //= 2

        # return min(b, a, l, o, n)