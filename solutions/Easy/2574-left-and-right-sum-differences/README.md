<!-- STREAKFORGE:START -->
# 2574. [Left and Right Sum Differences](https://leetcode.com/problems/left-and-right-sum-differences/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`left-and-right-sum-differences.java`](./left-and-right-sum-differences.java)
- **Language**: `Java`
- **Topics**: `Array`, `Prefix Sum`
- **Submitted**: `Sat, 26 Dec 2026 09:45:12 GMT`

## 📝 Submitted Code

```java
class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int leftsum [] = new int[n];
        int rightsum [] = new int[n];
        int answer[] = new int[n];
        for (int j = 1; j < n; j++) {
            leftsum[j] = leftsum[j-1] + nums[j-1];
        }
        for(int j=n-2;j>=0;j--){
            rightsum[j]=rightsum[j+1]+nums[j+1];
        }
        for(int i =0;i<n;i++){
            answer[i] = Math.abs(leftsum[i] - rightsum[i]);
        }
        return answer;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
