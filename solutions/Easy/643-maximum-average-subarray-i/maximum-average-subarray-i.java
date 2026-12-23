// Problem: 643. Maximum Average Subarray I
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-23T08:28:23.119Z

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        long sum = 0 ;
        for(int i =0;i<nums.length;i++){
            sum+=nums[i];
        }long max = sum;
        for(int i = k;i<a.length;i++){
            sum = sum - nums[i-k] + nums[i];
            if(sum>max){
                max=sum;
            }
        }return max;
    }
}