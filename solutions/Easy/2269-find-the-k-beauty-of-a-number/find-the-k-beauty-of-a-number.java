// Problem: 2269. Find the K-Beauty of a Number
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-28T03:11:32.925Z

class Solution {
    public int divisorSubstrings(int num, int k) {
        String str = String.valueOf(num);
        int count=0;
        for(int i =0 ;i<=str.length()-k;i++){
            String twoNums = str.substring(i,i+k);
            int val = Integer.parseInt(twoNums);
            if(val!=0 && num%val==0){
                count++;

            }    
        }
        return count;
    }
}