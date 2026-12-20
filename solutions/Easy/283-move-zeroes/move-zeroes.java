// Problem: 283. Move Zeroes
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-20T07:38:38.455Z

class Solution {
    public void moveZeroes(int[] nums) {
        int j =0;
        for( int i =0;i<nums.length;i++){
            if(nums[i]!=0){
                int temp = nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                j++;
            }
        }
    }
}