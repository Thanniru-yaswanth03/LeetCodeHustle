<!-- STREAKFORGE:START -->
# 167. [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)

![Difficulty: Medium](https://img.shields.io/badge/Difficulty-Medium-orange.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`two-sum-ii-input-array-is-sorted.java`](./two-sum-ii-input-array-is-sorted.java)
- **Language**: `Java`
- **Topics**: `Array`, `Two Pointers`, `Binary Search`
- **Submitted**: `Fri, 25 Dec 2026 10:33:24 GMT`

## 📝 Submitted Code

```java
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length-1;
        while(l<r){
            int sum = numbers[l]+numbers[r];
            if(sum==target){
                return new int[]{l+1,r+1};
            }
            if(sum>target){
                r--;
            }else{
                l++;
            }
        }
        return new int[]{};
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
