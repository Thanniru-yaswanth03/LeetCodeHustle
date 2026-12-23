// Problem: 88. Merge Sorted Array
// Difficulty: Easy
// Language: Java
// Performance: 2 ms (20.8%), 43.6 MB (8.5%)
// Submitted: 2026-12-23T07:35:37.009Z

class Solution {

    public void merge(int[] nums1, int m, int[] nums2, int n) {

        // nums1 has m actual elements and n empty spaces.
        // Total size of nums1 is m + n.
        int n1l = m + n;

        // Copy all elements of nums2 into the empty portion of nums1.
        for (int i = 0; i < n; i++) {
            nums1[m + i] = nums2[i];
        }

        // Sort the combined array in non-decreasing order.
        // Compare each element with the elements after it
        // and swap if the current element is greater.
        for (int i = 0; i < n1l; i++) {

            for (int j = i + 1; j < n1l; j++) {

                if (nums1[i] > nums1[j]) {

                    int temp = nums1[i];
                    nums1[i] = nums1[j];
                    nums1[j] = temp;
                }
            }
        }
    }
}