/*
824. Goat Latin

You are given a string sentence that consist of words separated by spaces. Each word consists of lowercase and uppercase letters only.

We would like to convert the sentence to "Goat Latin" (a made-up language similar to Pig Latin.) The rules of Goat Latin are as follows:

If a word begins with a vowel ('a', 'e', 'i', 'o', or 'u'), append "ma" to the end of the word.
For example, the word "apple" becomes "applema".
If a word begins with a consonant (i.e., not a vowel), remove the first letter and append it to the end, then add "ma".
For example, the word "goat" becomes "oatgma".
Add one letter 'a' to the end of each word per its word index in the sentence, starting with 1.
For example, the first word gets "a" added to the end, the second word gets "aa" added to the end, and so on.
Return the final sentence representing the conversion from sentence to Goat Latin.

Example 1: Input: sentence = "I speak Goat Latin" 
Output: "Imaa peaksmaaa oatGmaaaa atinLmaaaaa"

Difficulty : Easy
*/

class Solution {
    public String toGoatLatin(String sentence) {
        
        StringBuilder result = new StringBuilder();
        
        String[] words = sentence.split(" ");

        String vowels = "aeiouAEIOU";

        for (int i = 0; i < words.length; i++) {

            String word = words[i];
            char first = word.charAt(0);

            if (vowels.indexOf(first) != -1) {
                result.append(word);
            }
            else {
                result.append(word.substring(1));
                result.append(first);
            }

            result.append("ma");
            result.append("a".repeat(i + 1));

            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();

    }
}

/* 
Method	        Purpose	                                    Example
"split("" "")"	Separate words	                            """a b"" → array of words"
indexOf(ch)	    Check character existence	                """aeiou"".indexOf('e') → 1"
substring(1)	Extract everything after first character	"""Goat"" → ""oat"""
repeat(n)	    Repeat a string n times	                    """a"".repeat(3) → ""aaa"""
*/