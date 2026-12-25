// Problem: 167. Two Sum II - Input Array Is Sorted
// Difficulty: Medium
// Language: Java
// Submitted: 2026-12-25T10:33:24.661Z

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length-1;
        while(l<r){
            int sum = numbers[l]+numbers[r];
            if(sum==target){
                return new int[]{l+1,r+1};
            }
            if(sum>target){
                r--;
            }else{
                l++;
            }
        }
        return new int[]{};
    }
}