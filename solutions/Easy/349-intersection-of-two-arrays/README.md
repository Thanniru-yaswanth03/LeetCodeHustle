<!-- STREAKFORGE:START -->
# 349. [Intersection of Two Arrays](https://leetcode.com/problems/intersection-of-two-arrays/)

![Difficulty: Easy](https://img.shields.io/badge/Difficulty-Easy-brightgreen.svg)
![Language: Java](https://img.shields.io/badge/Language-Java-blue.svg)
![Status: Accepted](https://img.shields.io/badge/Status-Accepted-brightgreen.svg)

## 📊 Status

- **Verdict**: Accepted

## 💻 Solution Details

- **File**: [`intersection-of-two-arrays.java`](./intersection-of-two-arrays.java)
- **Language**: `Java`
- **Topics**: `Array`, `Hash Table`, `Two Pointers`, `Binary Search`, `Sorting`
- **Submitted**: `Fri, 25 Dec 2026 07:37:34 GMT`

## 📝 Submitted Code

```java
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();
        for(int num:nums1){
            set.add(num);
        }
        for(int num : nums2){
            if(set.contains(num)){
                result.add(num);
            }
        }
        int []arr= new int[result.size()];
        int i =0;
        for(int num:result){
            arr[i]=num;
            i++;
        }
        return arr;
    }
}
```

---
*Synchronized automatically by [StreakForge](https://github.com/streakforge).*
<!-- STREAKFORGE:END -->
