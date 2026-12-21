// Problem: 151. Reverse Words in a String
// Difficulty: Medium
// Language: Java
// Submitted: 2026-12-21T11:51:47.805Z

class Solution {
    public String reverseWords(String s) {
      String [] words= s.trim().split(" +");
      StringBuilder result = new StringBuilder();
      for(int i = words.length -1;i>=0;i--){
            result.append(words[i]);
            if(i>0){
                result.append(" ");
            }
      }  
      return result.toString();
    }
}