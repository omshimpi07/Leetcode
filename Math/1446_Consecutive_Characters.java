/*
1446. Consecutive Characters

The power of the string is the maximum length of a non-empty substring that contains only one unique character.
Given a string s, return the power of s.

Example 1: Input: s = "leetcode" Output: 2
Explanation: The substring "ee" is of length 2 with the character 'e' only.
Example 2: Input: s = "abbcccddddeeeeedcba"Output: 5
Explanation: The substring "eeeee" is of length 5 with the character 'e' only.

difficulty : Easy
*/

class Solution {
    public int maxPower(String s) {
        // int count = 1;
        // int max = 1;

        // for (int i = 1; i < s.length(); i++) {

        //     if (s.charAt(i) == s.charAt(i - 1)) {
        //         count++;
        //     }
        //     else {
        //         count = 1;
        //     }

        //     max = Math.max(max, count);
        // }

        // return max;

        int left = 0;
        int max = 1;

        for (int right = 1; right < s.length(); right++) {

            if (s.charAt(right) != s.charAt(right - 1)) {
                left = right;
            }

            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}