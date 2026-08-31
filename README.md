# Unit 8 Lab 1 - GitHub and JUnit

## Student Information
* **Student Name:** Michael Jerez-Arjona
* **GitHub Repository URL:** https://github.com

---

## Commit Reflections

### Commit 2: Task 1 (getGrade)
* **What was the bug?** 
  The logical operators in the nested conditional statements were inverted. If a student scored higher than 90, the program incorrectly returned "Meets" instead of "Exceeds", and if they scored over 80, it returned "Exceeds".
* **How was it fixed?** 
  Swapped the string return values inside the conditionals so that scores above 90 return "Exceeds" and scores above 80 return "Meets".

### Commit 3: Task 2 (sumEvenNumbers)
* **What was the bug?** 
  There were two bugs: First, the `sum` tracker variable was initialized to 1 instead of 0, throwing off the accumulation math. Second, the loop boundary condition used `<=` instead of `<`, causing the program to look past the array boundaries and crash with an `ArrayIndexOutOfBoundsException`.
* **How was it fixed?** 
  Initialized `sum` to 0 and changed the loop continuation condition to `i < values.length`.

### Commit 4: Task 3 (sumRange)
- **What was the bug?** The method did not account for inverted bounds where the `start` parameter was larger than the `end` parameter (e.g., `sumRange(10, 5)`). This caused the loop condition to evaluate as false immediately, returning a sum of 0 and failing the JUnit tests.
- **How was it fixed?** Added a conditional check at the beginning of the method to detect if `start > end`. If true, a temporary variable is used to swap the values of `start` and `end`, allowing the loop to execute cleanly across the inclusive range.
  

---

## Overall Reflection

### 1. What is the value of using a Version Control System like Git/GitHub when developing software?
Using version control allows developers to track adjustments linearly, back up work safely to remote servers, and experiment with code fixes without risk of permanently breaking a functional version. If a bug is introduced, developers can cleanly revert back to an earlier working snapshot.

### 2. How do automated frameworks like JUnit improve the process of debugging code?
JUnit automates software validation by testing edge cases instantly, eliminating tedious manual print statements. It highlights the exact failure discrepancies (Expected vs. Actual results), allowing developers to pinpoint pinpoint regressions the exact moment code logic breaks.

### 3. Describe your workflow during this lab. How did running tests and making commits step-by-step help you write correct code?
The step-by-step isolation made complex debugging very manageable. By running a test suite, fixing just one single method, verifying the pass status, and committing immediately, I guaranteed that past fixes stayed safe. This isolated my focus entirely to one functional problem at a time.
