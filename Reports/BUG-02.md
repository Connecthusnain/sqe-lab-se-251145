# Defect Report: BUG-02

| Field | Details |
| :--- | :--- |
| **Defect ID** | BUG-02 |
| **Title / Problem** | `multiply()` adds the two numbers (`a + b`) instead of multiplying them (`a * b`) |
| **Steps to reproduce** | 1. Open `Calculator.java` and run `mvn test` inside `sqe-lab`<br>2. Execute `calc.multiply(4, 3)` and `calc.multiply(-4, 3)` in `CalculatorTest.java` |
| **Expected result** | `calc.multiply(4, 3)` returns `12` and `calc.multiply(-4, 3)` returns `-12` |
| **Actual result** | `calc.multiply(4, 3)` returned `7` and `calc.multiply(-4, 3)` returned `-1` |
| **Severity / Priority** | High / High |
| **Status** | Fixed *(initially Open when caught by `CalculatorTest`; fixed by changing `return a + b;` to `return a * b;` and re-running `mvn test`)* |
