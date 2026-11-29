# Lab 03 — Black-Box Testing

Husnain Salamat  
SE-251145

## Objective

Design black-box tests for the inclusive marks range of 0 to 100.

## Procedure and Test Cases

Split the input range into three equivalence partitions. Select one value from each, then test the lower and upper boundaries and their immediate neighbors.

| Technique | Inputs and expected behavior |
| --- | --- |
| Equivalence partitioning | −10 rejected, 50 accepted, 110 rejected |
| Boundary value analysis | −1 rejected, 0 accepted, 1 accepted, 99 accepted, 100 accepted, 101 rejected |

The [workbook](lab03-task-marks.xlsx) lists all nine cases and their expected behavior.

## Results and Observations

All nine cases are marked Not Run. The manual requires the instructor-provided MarksEntryChecker.java, which was unavailable in the project, attachments, Desktop, and Downloads. Actual results and defect findings are pending execution.

## Screenshots

The workbook provides the designed cases. Program execution evidence is pending receipt of the instructor's source file.

## Conclusion

The cases cover all three partitions and all six required boundary values.
