<!-- STREAKFORGE:START -->
# 557. [Reverse Words in a String III](https://leetcode.com/problems/reverse-words-in-a-string-iii/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`reverse-words-in-a-string-iii.java`](./reverse-words-in-a-string-iii.java)
- **Language**: `Java`
- **Topics**: `Two Pointers`, `String`
- **Submitted**: `Fri, 25 Dec 2026 10:53:30 GMT`

## 📝 Submitted Code

```java
class Solution {
    public String reverseWords(String s) {
        String[] words = s.split(" ");

        for (int i = 0; i < words.length; i++) {
            char[] chars = words[i].toCharArray();

            int l = 0;
            int r = chars.length - 1;

            while (l < r) {
                char temp = chars[l];
                chars[l] = chars[r];
                chars[r] = temp;

                l++;
                r--;
            }

            words[i] = new String(chars);
        }

        return String.join(" ", words);
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
