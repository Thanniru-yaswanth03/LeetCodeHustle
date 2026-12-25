// Problem: 344. Reverse String
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-25T08:12:05.993Z

class Solution {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            // Swap characters
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp; 
            left++;
            right--;

            // Update pointers
        }
    }
}