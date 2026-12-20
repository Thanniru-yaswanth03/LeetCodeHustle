// Problem: 1480. Running Sum of 1d Array
// Difficulty: Easy
// Language: Java
// Performance: 42.5 MB (0.0%)
// Submitted: 2026-12-20T07:02:59.529Z

class Solution {
    public int[] runningSum(int[] nums) {
        int sum =0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }return nums; 
    }
}