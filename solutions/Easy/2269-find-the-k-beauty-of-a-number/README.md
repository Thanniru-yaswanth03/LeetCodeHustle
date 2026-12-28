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
- **Submitted**: `Mon, 28 Dec 2026 03:05:00 GMT`

## 📝 Submitted Code

```java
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
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
