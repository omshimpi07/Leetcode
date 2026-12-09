/*
2108. Find First Palindromic String in the Array

Given an array of strings words, return the first palindromic string in the array. If there is no such string, return an empty string "".
A string is palindromic if it reads the same forward and backward.

Example 1: Input: words = ["abc","car","ada","racecar","cool"]
Output: "ada"
Explanation: The first string that is palindromic is "ada".
Note that "racecar" is also palindromic, but it is not the first.

Difficulty : Easy
*/

class Solution {
    public String firstPalindrome(String[] words) {
        for (String word : words) {

            int left = 0;
            int right = word.length() - 1;

            while (left < right) {

                if (word.charAt(left) != word.charAt(right)) {
                    break;
                }

                left++;
                right--;
            }

            if (left >= right) {
                return word;
            }
        }

        return "";
    }
}