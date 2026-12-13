# Perfect Squares in a Range

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given two given numbers  **a**  and  **b**  where 1<=a<=b, find the number of perfect squares between a and b (a and b inclusive).

 **Example:** 

```
Input: a = 3, b = 8
Output: 1
Explanation: There is only 1 perfect square between 3 and 8. i.e. 4
```

```
Input: a = 9, b = 25
Output: 3
Explanation: There are 3 perfect squares between 9 and 25. i.e. 9, 16, and 25.
```

 **Constraints:** 
1 <= a <= b <= 105

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T17:04:14.593Z  

```java
class Solution {
    static int numOfPerfectSquares(int a, int b) {
        // code here
        int count = 0;
        for(int i = a ; i <= b ; i++){
            int root = (int)Math.sqrt(i);
            if(root * root == i){
                count++;
            }
        }
        return count;
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/perfect-squares-in-a-range2253/1)