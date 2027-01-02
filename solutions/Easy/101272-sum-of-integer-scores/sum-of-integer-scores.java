// Problem: 101272. Sum of Integer Scores
// Difficulty: Easy
// Language: Java
// Performance: 3 ms (100.0%), 46.6 MB (0.0%)
// Submitted: 2027-01-02T14:58:44.673Z

class Solution {
    public int scoresSum(int[] nums) {
        int score = 0;

        for (int i = 0; i < nums.length; i++) {
            int[] freq = new int[10];
            int num = nums[i];

            while (num > 0) {
                int digit = num % 10;
                freq[digit]++;
                num /= 10;
            }

            for (int j = 0; j < freq.length; j++) {
                if (freq[j] >= 2) {
                    score += j * freq[j];
                }
            }
        }

        return score;
    }
}