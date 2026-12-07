# Diamond Shape Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given a number  **n**, print a diamond-shaped star pattern consisting of 2n rows, where the number of stars increases from 1 to n and then decreases from n to 1, forming a diamond.

 **Examples:** 

```
Input: n = 5
Output:

```

```
Input: n = 3
Output:

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T06:27:37.834Z  

```java
class Solution {
    public void printDiamond(int n) {
        // code here
        
        //first half
        for(int i = 1 ; i <= n ; i++){
            //for spaces
            for(int j = 1 ; j<=n-i ; j++){
                System.out.print(" ");
            }
            //for stars
            for(int k = 1 ; k<=i ; k++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
        //second half
        //first half
        for(int i = n ; i >= 1 ; i--){
            //for spaces
            for(int j = n ; j > i ; j--){
                System.out.print(" ");
            }
            //for stars
            for(int k = 1 ; k<=i ; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/pattern/1)