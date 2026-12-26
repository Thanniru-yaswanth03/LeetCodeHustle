// Problem: 303. Range Sum Query - Immutable
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-26T09:03:46.962Z

class NumArray {

    // Declare prefix array
    int[] prefix;

    // Constructor: Build the prefix sum array
    public NumArray(int[] nums) {

        // Allocate memory
        prefix = new int[nums.length];

        // Initialize the first element
        prefix[0] = nums[0];

        // Calculate cumulative sums
        for (int i = 1; i < nums.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
    }

    // Return the sum between left and right
    public int sumRange(int left, int right) {

        // Case 1: Range starts at index 0
        if (left == 0) {
            return prefix[right];
        }

        // Case 2: Subtract the unwanted prefix
        return prefix[right] - prefix[left - 1];
    }
}