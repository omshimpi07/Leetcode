/*
1189. Maximum Number of Balloons

Given a string text, you want to use the characters of text to form as many instances of the word "balloon" as possible.
You can use each character in text at most once. Return the maximum number of instances that can be formed.

Example 1 : Input: text = "nlaebolko" Output: 1

Difficulty : Easy
*/

class Solution {
    public int maxNumberOfBalloons(String text) {

        // int[] freq = new int[26];

        // for (int i = 0; i < text.length(); i++) {
        //     freq[text.charAt(i) - 'a']++;
        // }

        // int b = freq['b' - 'a'];
        // int a = freq['a' - 'a'];
        // int l = freq['l' - 'a'] / 2;
        // int o = freq['o' - 'a'] / 2;
        // int n = freq['n' - 'a'];

        // return Math.min(Math.min(b, a),  Math.min(Math.min(l, o), n));

        // int b = 0, a = 0, l = 0, o = 0, n = 0;

        // for (int i = 0; i < text.length(); i++) {

        //     char ch = text.charAt(i);

        //     if (ch == 'b') b++;
        //     else if (ch == 'a') a++;
        //     else if (ch == 'l') l++;
        //     else if (ch == 'o') o++;
        //     else if (ch == 'n') n++;
        // }

        // l /= 2;
        // o /= 2;

        // return Math.min(Math.min(b, a), Math.min(Math.min(l, o), n));

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int b = map.getOrDefault('b', 0);
        int a = map.getOrDefault('a', 0);
        int l = map.getOrDefault('l', 0) / 2;
        int o = map.getOrDefault('o', 0) / 2;
        int n = map.getOrDefault('n', 0);

        return Math.min(Math.min(b, a), Math.min(Math.min(l, o), n));

    }
}