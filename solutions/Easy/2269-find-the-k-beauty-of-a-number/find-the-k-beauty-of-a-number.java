// Problem: 2269. Find the K-Beauty of a Number
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-28T03:05:00.181Z

class Solution {
    public int divisorSubstrings(int num, int k) {
        String str = String.valueOf(num);
        for(int i =0 ;i<str.length();i++){
            string twoNums = str.substring(i,i+2);
            int val = Integer.parseInt(twoNums);
            if(num%val==0){
                k++;
            }
        }
        return k;
    }
}