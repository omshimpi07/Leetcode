/*
2506. Count Pairs Of Similar Strings

You are given a 0-indexed string array words.

Two strings are similar if they consist of the same characters.

For example, "abca" and "cba" are similar since both consist of characters 'a', 'b', and 'c'.
However, "abacba" and "bcfd" are not similar since they do not consist of the same characters.
Return the number of pairs (i, j) such that 0 <= i < j <= word.length - 1 and the two strings words[i] and words[j] are similar.

Example 1: Input: words = ["aba","aabb","abcd","bac","aabc"] Output: 2
Explanation: There are 2 pairs that satisfy the conditions:
- i = 0 and j = 1 : both words[0] and words[1] only consist of characters 'a' and 'b'. 
- i = 3 and j = 4 : both words[3] and words[4] only consist of characters 'a', 'b', and 'c'. 

Difficulty : Easy
*/


class Solution {
    public int similarPairs(String[] words) {
        HashMap<HashSet<Character>, Integer> map = new HashMap<>();

        int count = 0;

        // Traditional for loop
        // for (int i = 0; i < words.length; i++) {
        //     String word = words[i];

        for (String word : words) {

            HashSet<Character> set = new HashSet<>();

            for (int i = 0; i < word.length(); i++) {
                set.add(word.charAt(i));
            }

            count += map.getOrDefault(set, 0);

            map.put(set, map.getOrDefault(set, 0) + 1);
        }

        return count;

        //Java considers two HashSets equal when they contain exactly the same elements, regardless of insertion order.

    }
}