// Problem: 643. Maximum Average Subarray I
// Difficulty: Easy
// Language: Java
// Performance: 3 ms (89.6%), 69.4 MB (11.9%)
// Submitted: 2026-12-23T08:31:01.792Z

class Solution {
    public double findMaxAverage(int[] nums, int k) {
        long sum = 0;

        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        long max = sum;

        for (int i = k; i < nums.length; i++) {
            sum = sum - nums[i - k] + nums[i];

            if (sum > max) {
                max = sum;
            }
        }

        return (double) max / k;
    }
}