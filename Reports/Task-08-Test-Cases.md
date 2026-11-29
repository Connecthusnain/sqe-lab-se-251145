# Task 8: Test Cases for Calculator

**Student:** Husnain Salamat (`SE 251145`)  
**University:** DHA Suffa University  

## 1. Test Cases (While `multiply()` Had the Deliberate Fault `a + b`)

| TC ID | Feature | Input | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC-01 | `add()` | `a = 2, b = 3` | `5` | `5` | Pass |
| TC-02 | `subtract()` | `a = 7, b = 3` | `4` | `4` | Pass |
| TC-03 | `multiply()` | `a = 4, b = 3` | `12` | `7` | Fail |
| TC-04 | `multiply()` | `a = -4, b = 3` | `-12` | `-1` | Fail |
| TC-05 | `divide()` | `a = 10, b = 0` | `ArithmeticException` | `ArithmeticException` | Pass |

TC-03 and TC-04 failed and revealed **BUG-02** in `Calculator.multiply()`.

## 2. Test Cases (After Fixing `multiply()` to `a * b`)

| TC ID | Feature | Input | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC-01 | `add()` | `a = 2, b = 3` | `5` | `5` | Pass |
| TC-02 | `subtract()` | `a = 7, b = 3` | `4` | `4` | Pass |
| TC-03 | `multiply()` | `a = 4, b = 3` | `12` | `12` | Pass |
| TC-04 | `multiply()` | `a = -4, b = 3` | `-12` | `-12` | Pass |
| TC-05 | `divide()` | `a = 10, b = 0` | `ArithmeticException` | `ArithmeticException` | Pass |
