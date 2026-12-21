// Problem: 724. Find Pivot Index
// Difficulty: Easy
// Language: Java
// Performance: 1 ms (100.0%), 46.9 MB (54.8%)
// Submitted: 2026-12-21T02:50:52.592Z

// class Solution {

//     public int pivotIndex(int[] nums) {

//         // Calculate the total sum of all elements.
//         int total = 0;

//         for (int num : nums) {
//             total += num;
//         }

//         // Initially, there are no elements on the left of index 0,
//         // so the left sum starts at 0.
//         int left = 0;

//         /*
//          * For every index:
//          * TOTAL = LEFT + PIVOT + RIGHT
//          * Therefore:
//          * RIGHT = TOTAL - LEFT - PIVOT
//          *
//          * If LEFT == RIGHT, we found the pivot index.
//          * Otherwise, add the current element to the left sum
//          * before moving to the next index.
//          */
//         for (int i = 0; i < nums.length; i++) {

//             int right = total - left - nums[i];

//             if (left == right) {
//                 return i;
//             }

//             left += nums[i];
//         }

//         // No pivot index exists.
//         return -1;
//     }
// }

class Solution {
    public int pivotIndex(int[] nums) {
        int total = 0;
        for(int num :nums){
            total+=num;
        }
        int left =0;
        for(int  i =0 ;i<nums.length;i++){
            int right = total - left - nums[i];
            if(left == right){
                return i;
            };
            left+=nums[i];
        }
        return -1;
    }
}