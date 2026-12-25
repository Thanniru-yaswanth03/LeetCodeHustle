<!-- STREAKFORGE:START -->
# 1207. [Unique Number of Occurrences](https://leetcode.com/problems/unique-number-of-occurrences/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`unique-number-of-occurrences.java`](./unique-number-of-occurrences.java)
- **Language**: `Java`
- **Topics**: `Array`, `Hash Table`
- **Submitted**: `Fri, 25 Dec 2026 08:08:50 GMT`

## 📝 Submitted Code

```java
class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();

        for(int i:arr){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        // Count frequencies
        for(int num : map.values()){
            if(set.add(num)==false){
                return false;
            };
        }

        // Check duplicate frequencies

        return true;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
