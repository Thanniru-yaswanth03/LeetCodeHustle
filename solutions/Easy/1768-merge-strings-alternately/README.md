<!-- STREAKFORGE:START -->
# 1768. [Merge Strings Alternately](https://leetcode.com/problems/merge-strings-alternately/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`merge-strings-alternately.java`](./merge-strings-alternately.java)
- **Language**: `Java`
- **Topics**: `Two Pointers`, `String`
- **Submitted**: `Fri, 25 Dec 2026 08:47:09 GMT`

## 📝 Submitted Code

```java
class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i = 0;
        int j = 0;
        StringBuilder result = new StringBuilder();

        while (i < word1.length() || j < word2.length()) {
            if (i < word1.length()) {
                result.append(word1.charAt(i));
                i++;
            }

            if (j < word2.length()) {
                result.append(word2.charAt(j));
                j++;
            }
        }

        return result.toString();
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
