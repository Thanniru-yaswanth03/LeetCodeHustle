// Problem: 1876. Substrings of Size Three with Distinct Characters
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-28T08:58:20.615Z

class Solution {
    public int countGoodSubstrings(String s) {
        int k = 3;
        int count = 0;

        for (int i = 0; i <= s.length() - k; i++) {
            String three = s.substring(i, i + k);

            HashMap<Character, Integer> map = new HashMap<>();

            for (int j = 0; j < three.length(); j++) {
                // Get the character
                char ele = three.charAt(j);
                // Update its frequency
                int freq = map.getOrDefault(ele,0)+1;
                map.put(ele,freq);
            }

            if (map.size() == 3) {
                count++;
                 }
            // Check the map size
            // Increment count if valid
        }

        return count;
    }
}