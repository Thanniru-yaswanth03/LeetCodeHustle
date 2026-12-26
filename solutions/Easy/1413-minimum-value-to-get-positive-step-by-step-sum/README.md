<!-- STREAKFORGE:START -->
# 1413. [Minimum Value to Get Positive Step by Step Sum](https://leetcode.com/problems/minimum-value-to-get-positive-step-by-step-sum/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`minimum-value-to-get-positive-step-by-step-sum.java`](./minimum-value-to-get-positive-step-by-step-sum.java)
- **Language**: `Java`
- **Topics**: `Array`, `Prefix Sum`
- **Submitted**: `Sat, 26 Dec 2026 11:06:33 GMT`

## 📝 Submitted Code

```java
class Solution {
    public int minStartValue(int[] nums) {
        int sum =0;
        int min =0;
        for(int i =0;i<nums.length;i++){
            sum+=nums[i];
            if(sum<min){
                min=sum;
            }
        }
        return 1-min;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
