// Problem: 219. Contains Duplicate II
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-28T09:36:47.234Z

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            // Check if the current element is a duplicate
            if (!set.add(nums[i])) {
                return true;
            }

            // If window size exceeds k
            if (set.size()>k) {
                
                // Remove the outgoing element
                set.remove(nums[i-k]);
            }
        }

        return false;
    }
}