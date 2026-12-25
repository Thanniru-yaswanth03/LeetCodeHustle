// Problem: 217. Contains Duplicate
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-25T07:21:41.555Z

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int num:nums){
            set.add(num);
            if(set.add(num) ==false){
                set.contains(num);
            }
        }

        return false;
    }
}