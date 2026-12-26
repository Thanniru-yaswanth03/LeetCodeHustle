<!-- STREAKFORGE:START -->
# 303. [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`range-sum-query-immutable.java`](./range-sum-query-immutable.java)
- **Language**: `Java`
- **Topics**: `Array`, `Design`, `Prefix Sum`
- **Submitted**: `Sat, 26 Dec 2026 09:03:46 GMT`

## 📝 Submitted Code

```java
class NumArray {

    // Declare prefix array
    int[] prefix;

    // Constructor: Build the prefix sum array
    public NumArray(int[] nums) {

        // Allocate memory
        prefix = new int[nums.length];

        // Initialize the first element
        prefix[0] = nums[0];

        // Calculate cumulative sums
        for (int i = 1; i < nums.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
    }

    // Return the sum between left and right
    public int sumRange(int left, int right) {

        // Case 1: Range starts at index 0
        if (left == 0) {
            return prefix[right];
        }

        // Case 2: Subtract the unwanted prefix
        return prefix[right] - prefix[left - 1];
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
