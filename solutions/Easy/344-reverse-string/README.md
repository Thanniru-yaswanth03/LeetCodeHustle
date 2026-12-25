<!-- STREAKFORGE:START -->
# 344. [Reverse String](https://leetcode.com/problems/reverse-string/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`reverse-string.java`](./reverse-string.java)
- **Language**: `Java`
- **Topics**: `Two Pointers`, `String`
- **Submitted**: `Fri, 25 Dec 2026 08:12:05 GMT`

## 📝 Submitted Code

```java
class Solution {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            // Swap characters
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp; 
            left++;
            right--;

            // Update pointers
        }
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
