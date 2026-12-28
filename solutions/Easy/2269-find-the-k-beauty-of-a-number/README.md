<!-- STREAKFORGE:START -->
# 2269. [Find the K-Beauty of a Number](https://leetcode.com/problems/find-the-k-beauty-of-a-number/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`find-the-k-beauty-of-a-number.java`](./find-the-k-beauty-of-a-number.java)
- **Language**: `Java`
- **Topics**: `Math`, `String`, `Sliding Window`
- **Submitted**: `Mon, 28 Dec 2026 03:27:30 GMT`

## 📝 Submitted Code

```java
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
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
