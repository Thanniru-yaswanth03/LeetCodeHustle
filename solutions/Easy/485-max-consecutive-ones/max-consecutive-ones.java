// Problem: 485. Max Consecutive Ones
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-25T07:15:54.989Z

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int max = 0;

        for (int i = 0; i < nums.length; i++) {
            // Your logic
            if(nums[i]==1){
                count++;
                if(count>max){
                    max=count;
                }
            }else{
                count=0;
            }
        }

        return max;
    }
}