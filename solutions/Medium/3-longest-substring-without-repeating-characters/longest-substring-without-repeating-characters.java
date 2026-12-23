// Problem: 3. Longest Substring Without Repeating Characters
// Difficulty: Medium
// Language: Java
// Submitted: 2026-12-23T10:58:27.988Z

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left =0;
        int max=0;
        for(int right =0;right<s.length();right++){
            for(int i =left;i<right.length();i++){
                if(s.charAt(i)==s.charAt(right)){
                    left = i+1;
                    break; 
                }
            }
            int curr = right - left +1;
            if(curr>max){
                max=curr;
            }
        }
        return max;
    }
}