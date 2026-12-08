# Sum of Odd Squares

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a single integer  **n**, your task is to find the sum of the square of the first  **n** odd natural Numbers.

 **Examples:** 

```
Input: 2
Output: 10
Explanation: 12 + 32 = 10 
```

```
Input: 3
Output: 35
Explanation: 12 + 32 + 52 = 35  
```

 **Constraints:** 
1 ≤ n ≤ 800

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T05:17:40.859Z  

```java
class Solution {
    public int sumofodd(int n) {
        // code here
        int count = 0;
        for(int i = 1 ; i <= n*2 ; i++){
            if(i % 2 == 0){
            }else{
                count = count + (i * i);
            }
        }
        return count;
    }
};
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/power-of-pow-odd-numbers1103/1)