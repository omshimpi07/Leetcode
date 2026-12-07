/*
521. Longest Uncommon Subsequence I

Given two strings a and b, return the length of the longest uncommon subsequence between a and b. If no such uncommon subsequence exists, return -1.
An uncommon subsequence between two strings is a string that is a subsequence of exactly one of them.

Example 1: Input: a = "aba", b = "cdc" Output: 3
Explanation: One longest uncommon subsequence is "aba" because "aba" is a subsequence of "aba" but not "cdc".
Note that "cdc" is also a longest uncommon subsequence.

Difficulty : Easy
*/

class Solution {
    public int findLUSlength(String a, String b) {
        

        if (a.equals(b)) {
            return -1;
        }

        return Math.max(a.length(), b.length());
    }
}