# Defect Report: BUG-01

| Field | Details |
| :--- | :--- |
| **Defect ID** | BUG-01 |
| **Title / Problem** | `average()` returns a wrong value because the last element is skipped |
| **Steps to reproduce** | 1. Compile and run `Average.java`<br>2. Use the input array `{60, 70, 80}` |
| **Expected result** | `Average = 70.0` |
| **Actual result** | `Average = 43.333333333333336` |
| **Severity / Priority** | High / High |
| **Status** | Fixed *(initially Open when found; fixed in Task 2 by changing `i < marks.length - 1` to `i < marks.length`)* |
