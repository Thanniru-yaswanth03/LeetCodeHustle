// Problem: 977. Squares of a Sorted Array
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-24T06:43:01.219Z

class Solution {
    public int[] sortedSquares(int[] nums) {
        int result[]= new int [nums.length];
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            // Your logic
            int l = nums[left]*nums[left];
            int r = nums[right]*nums[right];

        }
        return Array.sort(nums);
    }
}