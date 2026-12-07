# LJAAS60 - Rating 650

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Positive and Negative

Write a program to check whether the three given numbers as input are  **Positive, Negative, or Zero**.

### Sample 1:
Input
Output

```
20  
0  
-95
```

```
Positive  
Zero  
Negative
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T05:42:47.537Z  

```java
import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        
        // Use a while loop to read all inputs until the end of the file
        while (scanner.hasNextInt()) {
            int num = scanner.nextInt();

            if (num > 0)
                System.out.println("Positive");
            else if (num < 0)
                System.out.println("Negative");
            else
                System.out.println("Zero");
        }
        
        scanner.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/LJAAS60)