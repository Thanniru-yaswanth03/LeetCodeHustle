# 1. [Two Sum](https://leetcode.com/problems/two-sum/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Python 3](https://img.shields.io/badge/Language-Python%203-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Performance Statistics

| Metric | Result | Benchmark |
| :--- | :--- | :--- |
| **Runtime** | **50 ms** | Beats **75.0%** of submissions |
| **Memory** | **16.0 MB** | Beats **70.0%** of submissions |

## 💻 Solution Details

- **File**: [`two-sum.py`](./two-sum.py)
- **Language**: `Python 3`
- **Submitted**: `Thu, 05 Nov 2026 10:38:15 GMT`

---
*Synchronized automatically with verified authenticity by [StreakForge](https://github.com/streakforge).*

<!-- STREAKFORGE:START -->
# 1. [Two Sum](https://leetcode.com/problems/two-sum/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Python 3](https://img.shields.io/badge/Language-Python%203-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`two-sum.py`](./two-sum.py)
- **Language**: `Python 3`
- **Topics**: `Array`, `Hash Table`
- **Submitted**: `Sat, 02 Jan 2027 03:30:57 GMT`

## 📝 Submitted Code

```python
class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        pair_idx = {}

        for i, num in enumerate(nums):
            if target - num in pair_idx:
                return [i, pair_idx[target - num]]
            pair_idx[num] = i
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
