// Problem: 88. Merge Sorted Array
// Difficulty: Easy
// Language: Java
// Performance: 42.0 MB (0.0%)
// Submitted: 2026-12-23T07:35:37.009Z

// class Solution {

//     public void merge(int[] nums1, int m, int[] nums2, int n) {

//         // nums1 has m actual elements and n empty spaces.
//         // Total size of nums1 is m + n.
//         int n1l = m + n;

//         // Copy all elements of nums2 into the empty portion of nums1.
//         for (int i = 0; i < n; i++) {
//             nums1[m + i] = nums2[i];
//         }

//         // Sort the combined array in non-decreasing order.
//         // Compare each element with the elements after it
//         // and swap if the current element is greater.
//         for (int i = 0; i < n1l; i++) {

//             for (int j = i + 1; j < n1l; j++) {

//                 if (nums1[i] > nums1[j]) {

//                     int temp = nums1[i];
//                     nums1[i] = nums1[j];
//                     nums1[j] = temp;
//                 }
//             }
//         }
//     }
// }


class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m-1;
        int j = n-1;
        int k = m+n-1;
        while(j>=0){
            if(i>=0 && nums1[i]>nums2[j]){
                nums1[k]=nums1[i];
                i--;
            }else{
                nums1[k]=nums2[j];
                j--;
            }
            k--;
        }
    }
}