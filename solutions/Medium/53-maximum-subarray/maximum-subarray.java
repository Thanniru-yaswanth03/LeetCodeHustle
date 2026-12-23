// Problem: 53. Maximum Subarray
// Difficulty: Medium
// Language: Java
// Submitted: 2026-12-23T10:03:03.668Z

class Solution {
    public int maxSubArray(int[] nums) {
        int curr=nums[0];
        int max=nums[0];
        for(int i =1;i<nums.length;i++){
            if(curr<0){
                curr=nums[i];
            }else{
                curr+=nums[i];
            }
            if(curr>max){
                max=curr;
            }
        }
        return max;
    }
}