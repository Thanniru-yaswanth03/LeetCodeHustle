# 3. [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-orange.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`longest-substring-without-repeating-characters.java`](./longest-substring-without-repeating-characters.java)
- **Language**: `Java`
- **Topics**: `Hash Table`, `String`, `Sliding Window`
- **Submitted**: `Wed, 23 Dec 2026 10:58:27 GMT`

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*

<!-- STREAKFORGE:START -->
# 3. [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-orange.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`longest-substring-without-repeating-characters.java`](./longest-substring-without-repeating-characters.java)
- **Language**: `Java`
- **Topics**: `Hash Table`, `String`, `Sliding Window`
- **Submitted**: `Wed, 30 Dec 2026 10:45:08 GMT`

## 📝 Submitted Code

```java
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left =0;
        int max=0;
        for(int right =0;right<s.length();right++){
            for(int i =left;i<right;i++){
                if(s.charAt(i)==s.charAt(right)){
                    left = i+1;
                    break; 
                }
            }
            int curr = right - left +1;
            if(curr>max){
                max=curr;
            }
        }
        return max;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
