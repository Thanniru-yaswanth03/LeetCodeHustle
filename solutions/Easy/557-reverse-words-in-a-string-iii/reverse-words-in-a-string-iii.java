// Problem: 557. Reverse Words in a String III
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-25T10:53:30.475Z

class Solution {
    public String reverseWords(String s) {
        String[] words = s.split(" ");

        for (int i = 0; i < words.length; i++) {
            char[] chars = words[i].toCharArray();

            int l = 0;
            int r = chars.length - 1;

            while (l < r) {
                char temp = chars[l];
                chars[l] = chars[r];
                chars[r] = temp;

                l++;
                r--;
            }

            words[i] = new String(chars);
        }

        return String.join(" ", words);
    }
}