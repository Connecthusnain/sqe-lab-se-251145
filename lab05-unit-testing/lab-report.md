# Lab 05 — Unit Testing with JUnit 5

Husnain Salamat  
SE-251145

## Objective

Verify the shopping cart's totals, input validation, discounts, and item removal with JUnit 5.

## Procedure and Implementation

Translate the six requirements into test cases and create a fresh cart in BeforeEach. The [implementation](src/main/java/com/sqelab/lab05/ShoppingCart.java) stores one entry per item name. A repeated name adds to the existing quantity and retains the original unit price. getTotal adds each price × quantity and applies the current discount. The [test class](src/test/java/com/sqelab/lab05/ShoppingCartTest.java) groups related assertions with assertAll and uses CSV inputs for validation and discount checks.

## Test Cases

| Case | Requirement | Input or action | Expected result |
| --- | --- | --- | --- |
| UT-01 | REQ-1, REQ-3, REQ-6 | Add 2 pens at 20 each | Count 2, total 40 |
| UT-02 | REQ-1, REQ-6 | Add 2 pens, then 3 more at 20 each | Count 5, total 100 |
| UT-03 | REQ-2 | Add an item with an empty name or a single space | IllegalArgumentException, count 0 |
| UT-04 | REQ-2 | Add a pen priced at 0 or −1 | IllegalArgumentException, count 0 |
| UT-05 | REQ-2 | Add 0 or −1 pens | IllegalArgumentException, count 0 |
| UT-06 | REQ-3, REQ-6 | Add 2 pens at 20 and 3 notebooks at 100 | Count 5, total 340 |
| UT-07 | REQ-4 | Apply 0%, 25%, or 50% to a 200 total | 200, 150, or 100 |
| UT-08 | REQ-4 | Apply −1% or 51% | IllegalArgumentException, total stays 200 |
| UT-09 | REQ-5, REQ-6 | Remove the pens from a cart with 2 pens and 1 notebook | True, count 1, total 100 |
| UT-10 | REQ-5 | Remove a pen from an empty cart | False, count 0 |

## Intentional Defect

Temporarily change `item.quantity += quantity;` to `item.quantity = quantity;` and run the duplicate-name test. Adding 2 pens and then 3 pens produced quantity 3 instead of 5 and total 60 instead of 100. Maven reported one failed test.

## Correction and Test Results

Restore `+=` and rerun the full Maven test suite. Maven reported BUILD SUCCESS with 16 tests run, 0 failures, 0 errors, and 0 skipped.

## Evidence

The [failing Maven log](screenshots/junit-failure.txt) and [successful Maven log](screenshots/junit-success.txt) contain the actual command output. The source and test class provide the implementation evidence.

## Conclusion

The duplicate-item test detected the deliberate defect. The corrected cart passed the full suite.
