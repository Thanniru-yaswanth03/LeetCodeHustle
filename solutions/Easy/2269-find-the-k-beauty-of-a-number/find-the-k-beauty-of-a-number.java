// Problem: 2269. Find the K-Beauty of a Number
// Difficulty: Easy
// Language: Java
// Submitted: 2026-12-28T03:27:30.573Z

class Solution {
    public int divisorSubstrings(int num, int k) {
        String str = String.valueOf(num);
        int count=0;
        for(int i =0 ;i<=str.length()-k;i++){
            //here -k means if we got only 1 ele left which is less than k then we cant get the divisor which is equal to k val so removing to get only valid div which are as same length as k; 
            String twoNums = str.substring(i,i+k);
            int val = Integer.parseInt(twoNums);
            if(val!=0 && num%val==0){
                count++;

            }    
        }
        return count;
    }
}