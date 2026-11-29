# Task 2: Average Program — Error, Fault, and Failure

**Student:** Husnain Salamat (`SE 251145`)  
**University:** DHA Suffa University  

## What Happened When We Ran the Original Program

Input marks: `{60, 70, 80}`

- **Original buggy output:** `Average = 43.333333333333336`
- **Expected output:** `Average = 70.0`

## Explanation in Simple Words

1. **Error (Mistake):**  
   The programmer made a thinking mistake while writing the `for` loop condition and wrote `marks.length - 1` instead of `marks.length`.

2. **Fault (Bug / Defect):**  
   The incorrect condition `i < marks.length - 1` inside `Average.java` is the fault in the code. Because `marks.length` is `3`, the loop only runs for `i = 0` (`60`) and `i = 1` (`70`), and skips the last mark (`80`). So `sum` becomes `60 + 70 = 130` instead of `210`.

3. **Failure:**  
   When the program runs, it divides `130` by `3` and prints `Average = 43.333333333333336` instead of the right answer `70.0`. That wrong result shown to the user is the failure.

## Fix Applied

Changed line 5 in [Average.java](../Task-02/Average.java):

- **Before:** `for (int i = 0; i < marks.length - 1; i++)`
- **After:** `for (int i = 0; i < marks.length; i++)`

After recompiling and running `Average.java`, the output is confirmed as:

`Average = 70.0`
