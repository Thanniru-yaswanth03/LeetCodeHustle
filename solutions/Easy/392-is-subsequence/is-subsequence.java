// Problem: 392. Is Subsequence
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-21T11:37:49.804Z

class Solution {
    public boolean isSubsequence(String s, String t) {
        int i =0;
        int j =0;
       while(i<s.length() && j<t.length()){
            if(s.charAt(i)== t.charAt(j)){
                i++;
            }j++;
       }
       return i == s.length();
    }
}