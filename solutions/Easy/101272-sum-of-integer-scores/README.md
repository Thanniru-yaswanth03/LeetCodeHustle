<!-- STREAKFORGE:START -->
# 101272. [Sum of Integer Scores](https://leetcode.com/problems/sum-of-integer-scores/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Performance Statistics

| Metric | Result | Benchmark |
| :--- | :--- | :--- |
| **Runtime** | **3 ms** | Beats **100.0%** of submissions |
| **Memory** | **46.6 MB** | Beats **0.0%** of submissions |

## 💻 Solution Details

- **File**: [`sum-of-integer-scores.java`](./sum-of-integer-scores.java)
- **Language**: `Java`
- **Topics**: `Algorithms`
- **Submitted**: `Sat, 02 Jan 2027 14:58:44 GMT`

## 📝 Submitted Code

```java
class Solution {
    public int scoresSum(int[] nums) {
        int score = 0;

        for (int i = 0; i < nums.length; i++) {
            int[] freq = new int[10];
            int num = nums[i];

            while (num > 0) {
                int digit = num % 10;
                freq[digit]++;
                num /= 10;
            }

            for (int j = 0; j < freq.length; j++) {
                if (freq[j] >= 2) {
                    score += j * freq[j];
                }
            }
        }

        return score;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
