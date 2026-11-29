# Course Registration Test Plan

Husnain Salamat  
SE-251145

## 1. Introduction

This plan covers manual testing of the Course Registration module of the University Student Portal.

## 2. Objectives

Check that students can add eligible courses and drop registered courses before the deadline. Check that registration rules reject invalid requests. Map all five requirements to test cases.

## 3. Scope

This plan covers course add and drop actions for a logged-in student in a test semester. Each case starts with its specified registration count, seat availability, and deadline state.

## 4. Test Items

The Course Registration page, its Add action, the Registered Courses list, and its Drop action are the test items.

## 5. Features to Be Tested

| ID | Requirement |
| --- | --- |
| REQ-01 | A logged-in student can add an open course with available seats. |
| REQ-02 | A student cannot add a full course. |
| REQ-03 | A student cannot register for more than six courses per semester. |
| REQ-04 | A student cannot add the same course twice. |
| REQ-05 | A student can drop a registered course before the deadline. |

## 6. Features Not to Be Tested

Login, fee payment, timetable clashes, and performance are outside this plan. Login is a precondition for the registration checks.

## 7. Test Approach

Use manual black-box tests, including positive and negative cases and the sixth- and seventh-course boundaries. Use the RTM to check that each requirement has an assigned case. The test lead and tester are the named student. Draft the plan and cases on days 1 and 2, review the RTM on day 3, and schedule execution and defect recording for days 4 and 5 once the test portal is available.

## 8. Test Environment

Use macOS, Chrome, VS Code, and WPS Spreadsheet. Use a test portal with student S1001 and resettable records for open courses SE-201, SE-206, and SE-207, full course CS-305, and closed course CS-410. Set up registered courses and deadline states before the relevant cases.

## 9. Entry and Exit Criteria

Start execution after the requirements are approved, the test portal is available, and the fixtures are ready. Finish execution after all planned cases have run, every requirement has a mapped case, and all high-priority defects are resolved.

## 10. Deliverables

The deliverables are this plan, the TestCases and RTM sheets in lab02-course-registration.xlsx, and the lab report with screenshots. Record any defects found during portal execution.

## 11. Risks and Mitigation

| Risk | Mitigation |
| --- | --- |
| Test portal is unavailable | Prepare cases and confirm access to a test environment before scheduling execution. |
| Seat counts, registrations, or deadlines change between cases | Restore the test data before each case. |
| Requirements change | Update the affected cases and recalculate RTM coverage. |
