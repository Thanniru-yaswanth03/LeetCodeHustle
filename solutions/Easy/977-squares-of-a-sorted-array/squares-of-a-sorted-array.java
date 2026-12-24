// Problem: 977. Squares of a Sorted Array
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-24T06:56:51.630Z

class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] result = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;
        int k = nums.length - 1;

        while (left <= right) {
            int l = nums[left] * nums[left];
            int r = nums[right] * nums[right];

            if (l > r) {
                result[k]=l;
                l++;
                // Store l at result[k]
                // Move left pointer
            } else {
                result[k]=r;
                r--;
                // Store r at result[k]
                // Move right pointer
            }

            k--;
        }

        return result;
    }
}