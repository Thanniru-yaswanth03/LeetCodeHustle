<!-- STREAKFORGE:START -->
# 1456. [Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/)

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-orange.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`maximum-number-of-vowels-in-a-substring-of-given-length.java`](./maximum-number-of-vowels-in-a-substring-of-given-length.java)
- **Language**: `Java`
- **Topics**: `String`, `Sliding Window`
- **Submitted**: `Mon, 28 Dec 2026 07:33:24 GMT`

## 📝 Submitted Code

```java
// class Solution {
//     public int maxVowels(String s, int k) {
//         int max =0;
//         for(int i =0 ;i<=s.length()-k;i++){
//             String part = s.substring(i,i+k);
//             String vowels = "aeiou";
//             int count =0;
//             for( int j=0;j<part.length();j++){
//                 char ch = part.charAt(j);
//                 if (vowels.indexOf(ch) != -1) {
//                         count++;
//                     }
//                 }if(count>max){
//                     max = count;
//                 }
//             }
//         return max;
//     }
// }
class Solution {
    public int maxVowels(String s, int k) {
        String vowels = "aeiou";
        int count = 0;

        // Count vowels in the first window
        for (int i = 0; i < k; i++) {
            if (vowels.indexOf(s.charAt(i)) != -1) {
                count++;
            }
        }
        int max = count;

        // Slide the window one position at a time
        for (int i = k; i < s.length(); i++) {
            // Remove outgoing vowel
            if (vowels.indexOf(s.charAt(i - k)) != -1) {
                count--;
            }

            // Add incoming vowel
            if (vowels.indexOf(s.charAt(i)) != -1) {
                count++;
            }

            // Update maximum vowel count
            max = Math.max(max, count);
        }
        return max;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
