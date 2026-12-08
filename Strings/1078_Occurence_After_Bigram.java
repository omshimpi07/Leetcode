/*
1078. Occurrences After Bigram

Given two strings first and second, consider occurrences in some text of the form "first second third", where second comes immediately after first, and third comes immediately after second.
Return an array of all the words third for each occurrence of "first second third".

Example 1: Input: text = "alice is a good girl she is a good student", first = "a", second = "good"
Output: ["girl","student"]

Difficulty : Easy
*/

class Solution {
    public String[] findOcurrences(String text, String first, String second) {

        String[] words = text.split(" ");

        ArrayList<String> list = new ArrayList<>();

        for (int i = 0; i < words.length - 2; i++) {

            if (words[i].equals(first) &&
                words[i + 1].equals(second)) {

                list.add(words[i + 2]);
            }
        }

        return list.toArray(new String[0]);
    }
}