// Problem: 1480. Running Sum of 1d Array
// Difficulty: Easy
// Language: Java
// Performance: 42.0 MB (0.0%)
// Submitted: 2026-12-20T07:14:44.568Z

class Solution {
    public int[] runningSum(int[] nums) {
        int sum =0;
        for(int i=1;i<nums.length;i++){
            nums[i]=nums[i]+nums[i-1];
        }return nums; 
    }
}