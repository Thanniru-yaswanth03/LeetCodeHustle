// Problem: 2574. Left and Right Sum Differences
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-26T09:45:12.872Z

class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int leftsum [] = new int[n];
        int rightsum [] = new int[n];
        int answer[] = new int[n];
        for (int j = 1; j < n; j++) {
            leftsum[j] = leftsum[j-1] + nums[j-1];
        }
        for(int j=n-2;j>=0;j--){
            rightsum[j]=rightsum[j+1]+nums[j+1];
        }
        for(int i =0;i<n;i++){
            answer[i] = Math.abs(leftsum[i] - rightsum[i]);
        }
        return answer;
    }
}