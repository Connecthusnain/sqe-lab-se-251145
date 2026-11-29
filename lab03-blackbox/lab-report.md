# Lab 03 — Black-Box Testing

Husnain Salamat  
SE-251145

## Objective

Check that the marks-entry program accepts values from 0 through 100, inclusive.

## Procedure

Compile the original [MarksEntryChecker.java](MarksEntryChecker.java) and run it once per input. Compare the output with the expected result. The [classroom workbook](lab03-task-marks.xlsx) and Java source are unchanged from the [original submission](https://github.com/Connecthusnain/sqe-lab/commit/b5527bc379deee4e28b6a1aa2d05ace2e99362ee).

## Equivalence Partitioning

| Case | Partition | Input | Expected | Actual | Status |
| --- | --- | ---: | --- | --- | --- |
| TC-01 | Below 0 | -4 | Invalid marks | Invalid marks | Pass |
| TC-02 | 0 to 100 | 55 | Valid marks | Valid marks | Pass |
| TC-03 | Above 100 | 105 | Invalid marks | Invalid marks | Pass |

## Boundary Value Analysis

The classroom workbook covers the three equivalence partitions for the shortened class task. The six supplementary boundary checks are recorded here.

| Case | Input | Expected | Actual | Status |
| --- | ---: | --- | --- | --- |
| BVA-01 | -1 | Invalid marks | Invalid marks | Pass |
| BVA-02 | 0 | Valid marks | Valid marks | Pass |
| BVA-03 | 1 | Valid marks | Valid marks | Pass |
| BVA-04 | 99 | Valid marks | Valid marks | Pass |
| BVA-05 | 100 | Valid marks | Valid marks | Pass |
| BVA-06 | 101 | Invalid marks | Invalid marks | Pass |

## Observations

The rerun matched all three recorded classroom results. Both limits were accepted, and the nearest values outside the range were rejected. No defects were observed in the nine cases.

## Evidence

The [terminal log](screenshots/java-execution.txt) records compilation and all nine runs.

## Conclusion

The original classroom assignment was verified, and all supplementary boundary checks passed.
