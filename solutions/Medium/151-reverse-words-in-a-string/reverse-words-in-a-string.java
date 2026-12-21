// Problem: 151. Reverse Words in a String
// Difficulty: Medium
// Language: Java
// Performance: 41.9 MB (0.0%)
// Submitted: 2026-12-21T11:50:05.219Z

class Solution {
    public String reverseWords(String s) {
      String [] words= s.trim().split(" +");
      StringBuilder result = new StringBuilder();
      for(int i = words.length -1;i>=0;i--){
            result.append(" ");
      }  
      return result.toString();
    }
}