# Lab 04 — White-Box Testing

Husnain Salamat  
SE-251145

## Objective

Use the control flow of ResultChecker.getResult to select tests and calculate statement, branch, and path coverage.

## Procedure

Number each decision and return, draw the CFG, and calculate cyclomatic complexity. Specify one case per independent path, then compile ResultChecker.java and run the four inputs with Java 17. Record the output and mark the nodes, edges, and paths reached by each case.

## Control Flow Graph

![Control flow graph for ResultChecker](CFG.png)

[Editable diagrams.net file](CFG.drawio)

## Cyclomatic Complexity

The CFG has 9 nodes, 11 edges, and 3 predicates (nodes 2, 4, and 6).

- V(G) = E − N + 2 = 11 − 9 + 2 = 4.
- V(G) = P + 1 = 3 + 1 = 4.

## Independent Paths and Test Cases

| Case | Path | Marks | Attendance | Expected | Actual | Status |
| --- | --- | ---: | ---: | --- | --- | --- |
| WB-01 | P1 = 1 → 2 → 3 → 9 | 90 | 74% | Not Eligible | Not Eligible | Pass |
| WB-02 | P2 = 1 → 2 → 4 → 5 → 9 | 80 | 75% | Distinction | Distinction | Pass |
| WB-03 | P3 = 1 → 2 → 4 → 6 → 7 → 9 | 50 | 75% | Pass | Pass | Pass |
| WB-04 | P4 = 1 → 2 → 4 → 6 → 8 → 9 | 49 | 75% | Fail | Fail | Pass |

## Coverage Results

| Metric | Covered | Total | Coverage |
| --- | ---: | ---: | ---: |
| Statement | 7 | 7 | 100% |
| Branch | 6 | 6 | 100% |
| Independent path | 4 | 4 | 100% |

The statement count includes three decision nodes and four return nodes. The branch count includes both outcomes of each decision. Every case is required for full statement coverage because each reaches a different return. Every case is also required for full branch coverage because each takes a decision edge that the other cases skip. The [coverage workbook](lab04-coverage-table.xlsx) shows all node, edge, and path marks and calculates the percentages.

## Evidence

The CFG above is the actual diagram export. The [Java output](screenshots/java-execution.txt) is the execution record. The source and workbook are included as files.

## Conclusion

The four tests passed and covered all reachable paths in getResult.
