// Problem: 283. Move Zeroes
// Difficulty: Easy
// Language: Java
// Performance: 2 ms (97.7%), 47.9 MB (8.2%)
// Submitted: 2026-12-20T07:25:02.854Z

class Solution {
    public void moveZeroes(int[] nums) {
        
        int j = 0;

        for (int i = 0; i < nums.length; i++) {
            //easy peasy
            
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
    }
}