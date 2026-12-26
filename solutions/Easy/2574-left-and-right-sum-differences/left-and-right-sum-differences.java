// Problem: 2574. Left and Right Sum Differences
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-26T09:48:22.417Z

class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;

        int[] leftsum = new int[n];
        int[] rightsum = new int[n];
        int[] answer = new int[n];

        // Calculate left sum
        for (int i = 1; i < n; i++) {
            leftsum[i] = leftsum[i - 1] + nums[i - 1];
        }

        // Calculate right sum
        for (int i = n - 2; i >= 0; i--) {
            rightsum[i] = rightsum[i + 1] + nums[i + 1];
        }

        // Calculate absolute difference
        for (int i = 0; i < n; i++) {
            answer[i] = Math.abs(leftsum[i] - rightsum[i]);
        }

        return answer;
    }
}