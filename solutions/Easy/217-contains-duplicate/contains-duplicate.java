// Problem: 217. Contains Duplicate
// Difficulty: Easy
// Language: Java
// Performance: 16 ms (82.1%), 108.4 MB (19.4%)
// Submitted: 2026-12-25T07:25:42.877Z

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