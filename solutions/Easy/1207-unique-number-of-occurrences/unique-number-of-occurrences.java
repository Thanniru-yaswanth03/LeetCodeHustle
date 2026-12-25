// Problem: 1207. Unique Number of Occurrences
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-25T08:08:50.620Z

class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();

        for(int i:arr){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        // Count frequencies
        for(int num : map.values()){
            if(set.add(num)==false){
                return false;
            };
        }

        // Check duplicate frequencies

        return true;
    }
}