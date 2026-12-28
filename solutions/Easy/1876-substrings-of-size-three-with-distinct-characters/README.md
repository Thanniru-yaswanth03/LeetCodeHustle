<!-- STREAKFORGE:START -->
# 1876. [Substrings of Size Three with Distinct Characters](https://leetcode.com/problems/substrings-of-size-three-with-distinct-characters/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`substrings-of-size-three-with-distinct-characters.java`](./substrings-of-size-three-with-distinct-characters.java)
- **Language**: `Java`
- **Topics**: `Hash Table`, `String`, `Sliding Window`, `Counting`
- **Submitted**: `Mon, 28 Dec 2026 08:58:20 GMT`

## 📝 Submitted Code

```java
class Solution {
    public int countGoodSubstrings(String s) {
        int k = 3;
        int count = 0;

        for (int i = 0; i <= s.length() - k; i++) {
            String three = s.substring(i, i + k);

            HashMap<Character, Integer> map = new HashMap<>();

            for (int j = 0; j < three.length(); j++) {
                // Get the character
                char ele = three.charAt(j);
                // Update its frequency
                int freq = map.getOrDefault(ele,0)+1;
                map.put(ele,freq);
            }

            if (map.size() == 3) {
                count++;
                 }
            // Check the map size
            // Increment count if valid
        }

        return count;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
