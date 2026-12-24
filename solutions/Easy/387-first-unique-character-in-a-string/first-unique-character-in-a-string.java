// Problem: 387. First Unique Character in a String
// Difficulty: Easy
// Language: Java
// Performance: 41.9 MB (0.0%)
// Submitted: 2026-12-24T09:46:29.604Z

class Solution {
    public int firstUniqChar(String s) {
    HashMap<Character, Integer> map = new HashMap<>();        
    for(char ch : s.toCharArray()){
        map.put(ch, map.getOrDefault(ch,0)+1);
    }
    for(int i =0;i< s.length;i++){
        if(map.get(s.charAt(i) == 1) ){
            return i;
        }
    }
    return -1;
}
}