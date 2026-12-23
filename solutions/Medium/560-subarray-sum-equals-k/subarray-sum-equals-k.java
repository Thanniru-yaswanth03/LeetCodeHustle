// Problem: 560. Subarray Sum Equals K
// Difficulty: Medium
// Language: Java
// Submitted: 2026-12-23T10:17:39.205Z

class Solution {
    public int subarraySum(int[] nums, int k) {
        
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;

            for (int j = i; j < nums.length; j++) {
                sum += a[j];
                if (sum == k) {
                    count++;
                }
            }
        }
        return count;
    }
}