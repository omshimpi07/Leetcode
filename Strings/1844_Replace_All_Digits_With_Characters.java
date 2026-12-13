/*
1844. Replace All Digits with Characters

You are given a 0-indexed string s that has lowercase English letters in its even indices and digits in its odd indices.

You must perform an operation shift(c, x), where c is a character and x is a digit, that returns the xth character after c.

For example, shift('a', 5) = 'f' and shift('x', 0) = 'x'.
For every odd index i, you want to replace the digit s[i] with the result of the shift(s[i-1], s[i]) operation.

Return s after replacing all digits. It is guaranteed that shift(s[i-1], s[i]) will never exceed 'z'.

Note that shift(c, x) is not a preloaded function, but an operation to be implemented as part of the solution.

Example 1: Input: s = "a1c1e1" Output: "abcdef"
Explanation: The digits are replaced as follows:
- s[1] -> shift('a',1) = 'b'
- s[3] -> shift('c',1) = 'd'
- s[5] -> shift('e',1) = 'f'

Difficulty : Easy
*/


class Solution {
    public String replaceDigits(String s) {
        
        // char[] arr = s.toCharArray();

        // for (int i = 1; i < arr.length; i += 2) {

        //     int shift = arr[i] - '0';

        //     arr[i] = (char) (arr[i - 1] + shift);
        // }

        // return new String(arr);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (i % 2 == 0) {
                result.append(ch);
            }
            else {
                int shift = ch - '0';

                char shifted = (char) (s.charAt(i - 1) + shift);

                result.append(shifted);
            }
        }

        return result.toString();


    }
}