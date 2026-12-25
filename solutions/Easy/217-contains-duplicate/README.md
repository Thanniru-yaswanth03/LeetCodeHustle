<!-- STREAKFORGE:START -->
# 217. [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`contains-duplicate.java`](./contains-duplicate.java)
- **Language**: `Java`
- **Topics**: `Array`, `Hash Table`, `Sorting`
- **Submitted**: `Fri, 25 Dec 2026 07:21:41 GMT`

## 📝 Submitted Code

```java
class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int num:nums){
            set.add(num);
            if(set.add(num) ==false){
                set.contains(num);
            }
        }

        return false;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
