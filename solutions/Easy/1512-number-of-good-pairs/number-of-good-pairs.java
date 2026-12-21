// Problem: 1512. Number of Good Pairs
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-21T02:55:34.689Z

class Solution {
    public int numIdenticalPairs(int[] nums) {
        int total = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    total++;
                }
            }
        }

        return total;
    }
}