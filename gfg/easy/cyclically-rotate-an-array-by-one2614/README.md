# Rotate Array by One

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]**, rotate the array by one position in clockwise direction.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4, 5]
Output: [5, 1, 2, 3, 4]
Explanation: If we rotate arr by one position in clockwise 5 come to the front and remaining those are shifted to the end.
``` ```
Input: arr[] = [9, 8, 7, 6, 4, 2, 1, 3]
Output: [3, 9, 8, 7, 6, 4, 2, 1]
Explanation: After rotating clock-wise 3 comes in first position.
```

## Solution

**Language:** Java  
**Runtime:** 1.23 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T16:06:32.517Z  

```java
class Solution {
    public void rotate(int[] arr) {
        // code here
        int start = 0,end = arr.length - 1;
        while(end > start){
            int temp = arr[end];
            arr[end] = arr[start];
            arr[start] = temp;
            start++;
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/cyclically-rotate-an-array-by-one2614/1)