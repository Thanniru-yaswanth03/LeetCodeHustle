// Problem: 217. Contains Duplicate
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-25T07:27:21.181Z

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int num:nums){
            if(!set.add(num)){
                return true;
            };
        }

        return false;
    }
}