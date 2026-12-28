<!-- STREAKFORGE:START -->
# 219. [Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`contains-duplicate-ii.java`](./contains-duplicate-ii.java)
- **Language**: `Java`
- **Topics**: `Array`, `Hash Table`, `Sliding Window`
- **Submitted**: `Mon, 28 Dec 2026 09:36:47 GMT`

## 📝 Submitted Code

```java
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            // Check if the current element is a duplicate
            if (!set.add(nums[i])) {
                return true;
            }

            // If window size exceeds k
            if (set.size()>k) {
                
                // Remove the outgoing element
                set.remove(nums[i-k]);
            }
        }

        return false;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
