# Software Quality Engineering — Lab 01

- **Student Name:** Husnain Salamat
- **Student ID:** SE 251145
- **University:** DHA Suffa University (Department of Software Engineering)
- **Course:** Software Quality Engineering Lab (Fall 2026)

## Folder Structure

```text
SQE-Lab/
  Task-02/
    Average.java
  sqe-lab/
    .gitignore
    pom.xml
    src/main/java/com/dsu/sqe/Calculator.java
    src/test/java/com/dsu/sqe/CalculatorTest.java
  Reports/
    Task-02-Error-Fault-Failure.md
    BUG-01.md
    Task-04-QA-QC-Testing.md
    Task-05-Verification-Validation.md
    Task-08-Test-Cases.md
    BUG-02.md
    Task-09-GitHub-Guide.md
  Evidence/
    task-01-versions.txt
    task-02-buggy-output.txt
    task-02-fixed-output.txt
    task-06-build-success.txt
    task-07-build-failure.txt
    task-07-build-success.txt
    task-08-multiply-bug-failure.txt
    task-08-build-success.txt
  README.md
```

## Summary of Completed Tasks

1. **Task 1 — Software Installation:** Verified `java`, `javac`, `mvn`, and `git` versions and saved outputs in `Evidence/task-01-versions.txt` (user has their own screenshot).
2. **Task 2 — Average Program:** Ran the original `Average.java` (`43.333333333333336`), explained Error/Fault/Failure in `Reports/Task-02-Error-Fault-Failure.md`, fixed the loop condition, and confirmed `Average = 70.0`.
3. **Task 3 — Bug Report (BUG-01):** Documented `BUG-01` in `Reports/BUG-01.md`.
4. **Task 4 — QA, QC and Testing:** Answered all 5 classification questions in `Reports/Task-04-QA-QC-Testing.md`.
5. **Task 5 — Verification and Validation:** Answered all 4 classification questions in `Reports/Task-05-Verification-Validation.md`.
6. **Task 6 — Calculator Project:** Built Maven project `sqe-lab` with `Calculator` (`add`, `subtract`, `multiply`, `divide`) and 9 JUnit 5 tests in `CalculatorTest`, passing with `BUILD SUCCESS`.
7. **Task 7 — Failed Test:** Changed `testAdd` expected value from `5` to `6` to observe `BUILD FAILURE`, saved evidence, changed it back to `5`, and confirmed `BUILD SUCCESS`.
8. **Task 8 — Find a Bug:** Documented 5 test cases in `Reports/Task-08-Test-Cases.md`, introduced deliberate fault `a + b` in `multiply()`, caught it with `mvn test`, wrote `Reports/BUG-02.md`, fixed `multiply()`, and confirmed `BUILD SUCCESS`.
9. **Task 9 — GitHub:** Created `.gitignore` with `target/`, initialized local Git repo in `sqe-lab/`, committed with `"Lab 01"`, and prepared push commands in `Reports/Task-09-GitHub-Guide.md` (nothing pushed yet).
