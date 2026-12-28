// Problem: 1456. Maximum Number of Vowels in a Substring of Given Length
// Difficulty: Medium
// Language: Java
// Submitted: 2026-12-28T07:33:24.457Z

// class Solution {
//     public int maxVowels(String s, int k) {
//         int max =0;
//         for(int i =0 ;i<=s.length()-k;i++){
//             String part = s.substring(i,i+k);
//             String vowels = "aeiou";
//             int count =0;
//             for( int j=0;j<part.length();j++){
//                 char ch = part.charAt(j);
//                 if (vowels.indexOf(ch) != -1) {
//                         count++;
//                     }
//                 }if(count>max){
//                     max = count;
//                 }
//             }
//         return max;
//     }
// }
class Solution {
    public int maxVowels(String s, int k) {
        String vowels = "aeiou";
        int count = 0;

        // Count vowels in the first window
        for (int i = 0; i < k; i++) {
            if (vowels.indexOf(s.charAt(i)) != -1) {
                count++;
            }
        }
        int max = count;

        // Slide the window one position at a time
        for (int i = k; i < s.length(); i++) {
            // Remove outgoing vowel
            if (vowels.indexOf(s.charAt(i - k)) != -1) {
                count--;
            }

            // Add incoming vowel
            if (vowels.indexOf(s.charAt(i)) != -1) {
                count++;
            }

            // Update maximum vowel count
            max = Math.max(max, count);
        }
        return max;
    }
}