# Prime Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number **n**, find if it is a prime number or not.

 **Examples :** 

```
Input: n = 7
Output: true
Explanation: 7 has exactly two divisors: 1 and 7, making it a prime number.
``` ```
Input: n = 25
Output: false
Explanation: 25 has more than two divisors: 1, 5, and 25, so it is not a prime number.
``` ```
Input: n = 1
Output: false
Explanation: 1 has only one divisor (1 itself), which is not sufficient for it to be considered prime.
```

## Solution

**Language:** Java  
**Runtime:** 0.31 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T17:37:03.736Z  

```java
class Solution {
    static boolean isPrime(int n) {
        // code here
        boolean stat = true;
        if(n <= 1){
            stat = false;
        }
        for(int i = 2 ; i<n ; i++){
            if(n % i == 0){
                stat = false;
            }
        }
        return stat;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/prime-number2314/1)