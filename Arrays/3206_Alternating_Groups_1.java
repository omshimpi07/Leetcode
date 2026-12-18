/*
3206. Alternating Groups I

There is a circle of red and blue tiles. You are given an array of integers colors. The color of tile i is represented by colors[i]:
colors[i] == 0 means that tile i is red.
colors[i] == 1 means that tile i is blue.
Every 3 contiguous tiles in the circle with alternating colors (the middle tile has a different color from its left and right tiles) is called an alternating group.

Return the number of alternating groups.
Note that since colors represents a circle, the first and the last tiles are considered to be next to each other.

Example 1: Input: colors = [1,1,1] Output: 0

Difficulty : Easy
*/

class Solution {
    public int numberOfAlternatingGroups(int[] colors) {
        
        int n = colors.length;
        int count = 0;

        for (int i = 0; i < n; i++) {

            int left = colors[i];
            int middle = colors[(i + 1) % n];
            int right = colors[(i + 2) % n];

            if (left != middle && middle != right) {
                count++;
            }
        }

        return count;

    }
}