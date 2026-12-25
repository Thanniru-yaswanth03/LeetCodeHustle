<!-- STREAKFORGE:START -->
# 485. [Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`max-consecutive-ones.java`](./max-consecutive-ones.java)
- **Language**: `Java`
- **Topics**: `Array`
- **Submitted**: `Fri, 25 Dec 2026 07:15:54 GMT`

## 📝 Submitted Code

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int max = 0;

        for (int i = 0; i < nums.length; i++) {
            // Your logic
            if(nums[i]==1){
                count++;
                if(count>max){
                    max=count;
                }
            }else{
                count=0;
            }
        }

        return max;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
