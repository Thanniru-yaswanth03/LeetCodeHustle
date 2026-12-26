// Problem: 1413. Minimum Value to Get Positive Step by Step Sum
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-26T11:06:33.054Z

class Solution {
    public int minStartValue(int[] nums) {
        int sum =0;
        int min =0;
        for(int i =0;i<nums.length;i++){
            sum+=nums[i];
            if(sum<min){
                min=sum;
            }
        }
        return 1-min;
    }
}