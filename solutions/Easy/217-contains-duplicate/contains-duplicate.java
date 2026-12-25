// Problem: 217. Contains Duplicate
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-25T07:26:30.217Z

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int num:nums){
            if(set.add(num)==false){
                return true;
            };
        }

        return false;
    }
}