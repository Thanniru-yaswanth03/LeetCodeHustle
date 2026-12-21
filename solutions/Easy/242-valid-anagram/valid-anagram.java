// Problem: 242. Valid Anagram
// Difficulty: Easy
// Language: Java
// Performance: 41.8 MB (0.0%)
// Submitted: 2026-12-21T11:08:53.264Z

class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        int char_counts=new int[25];
        for(int i =0;i<s.length;i++){
            char_counts[s.charAt(i)-"a"]++
            char_counts[t.charAt(i)-"a"]--
        }
    }
}