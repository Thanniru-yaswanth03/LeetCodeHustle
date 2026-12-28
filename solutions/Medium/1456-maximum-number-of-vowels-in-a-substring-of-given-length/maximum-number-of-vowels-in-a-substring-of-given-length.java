// Problem: 1456. Maximum Number of Vowels in a Substring of Given Length
// Difficulty: Medium
// Language: Java
// Submitted: 2026-12-28T03:50:29.535Z

class Solution {
    public int maxVowels(String s, int k) {
        int max =0;
        for(int i =0 ;i<=s.length()-k;i++){
            String part = s.substring(i,i+k);
            String vowels = "aeiou";
            int count =0;
            for( int j=0;j<part.length();j++){
                char ch = part.charAt(j);
                if (vowels.indexOf(ch) != -1) {
                        count++;
                    }
                }if(count>max){
                    max = count;
                }
                
            }
            
        return max;
    }
}