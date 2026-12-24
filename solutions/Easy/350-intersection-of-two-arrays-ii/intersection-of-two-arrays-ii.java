// Problem: 350. Intersection of Two Arrays II
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-24T04:58:18.369Z

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int[] result = new int[Math.min(nums1.length, nums2.length)];
        int k = 0;

        // Store frequencies
        for (int x : nums1) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        // Find matching elements
        for (int x : nums2) {
            if (map.getOrDefault(x, 0) > 0) {
                result[k++] = x;
                map.put(x, map.get(x) - 1);
            }
        }

        return Arrays.copyOf(result, k);
    }
}