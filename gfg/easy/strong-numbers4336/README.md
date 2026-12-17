# Strong Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A Strong Number is a number whose value is equal to the sum of the factorials of its digits.

Given a positive integer **n**, find if it is a Strong Number.

 **Examples:** 

```
Input: 145
Output: true
Explanation: The sum of the factorials of its digits is: 1! + 4! + 5! = 1 + 24 + 120 = 145.
Since the sum equals the original number, 145 is a Strong Number.

``` ```
Input: 5314
Output: false
Explanation: The sum of the factorials of its digits is not equal to 5314. Therefore, it is not a Strong Number.
```

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T19:33:39.662Z  

```java
class Solution {
    public boolean isStrong(int n) {
        // code here
        int rem = 0,fact = 1,sum = 0,org = n;
        while(n>0){
            rem = n % 10;
            for(int i = rem ; i > 0 ; i--){
             fact = fact * i;   
            }
            n = n / 10;
            sum = sum + fact;
            fact = 1;
        }
        if(org == sum){
            return true;
        }
        else{
            return false;
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/strong-numbers4336/1)