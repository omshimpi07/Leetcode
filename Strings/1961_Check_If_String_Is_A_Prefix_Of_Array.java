/*
1961. Check If String Is a Prefix of Array

Given a string s and an array of strings words, determine whether s is a prefix string of words.
A string s is a prefix string of words if s can be made by concatenating the first k strings in words for some positive k no larger than words.length.
Return true if s is a prefix string of words, or false otherwise.

Example 1: Input: s = "iloveleetcode", words = ["i","love","leetcode","apples"] Output: true
Explanation:s can be made by concatenating "i", "love", and "leetcode" together.

Difficulty : Easy
*/

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        // StringBuilder sb = new StringBuilder();

        // // Traditional for loop
        // // for (int i = 0; i < words.length; i++) {
        // //     String word = words[i];
        // //     ...
        // // }

        // for (String word : words) {

        //     sb.append(word);

        //     if (sb.toString().equals(s)) {
        //         return true;
        //     }

        //     if (!s.startsWith(sb.toString())) {
        //         return false;
        //     }
        // }

        // return false;

        int index = 0;

        // Traditional for loop
        // for (int i = 0; i < words.length; i++) {
        //     String word = words[i];
        //     ...
        // }

        for (String word : words) {

            if (!s.startsWith(word, index)) {
                return false;
            }

            index += word.length();

            if (index == s.length()) {
                return true;
            }
        }

        return false;


    }
}