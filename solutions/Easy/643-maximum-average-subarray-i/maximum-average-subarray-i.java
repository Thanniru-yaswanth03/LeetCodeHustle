// Problem: 643. Maximum Average Subarray I
// Difficulty: Easy
// Language: Java
// Performance: 44.6 MB (0.0%)
// Submitted: 2026-12-23T08:30:17.804Z

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        long sum = 0 ;
        for(int i =0;i<k;i++){
            sum+=nums[i];
        }long max = sum;
        for(int i = k;i<nums.length;i++){
            sum = sum - nums[i-k] + nums[i];
            if(sum>max){
                max=sum;
            }
        }return max;
    }
}