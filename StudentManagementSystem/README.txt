StudentManagementSystem - README

Overview
--------
This folder implements a small student/course/enrollment system using Java and ArrayLists.
All classes are in the package: Codes.Labs.StudentManagementSystem

Key Classes
-----------
- `student.java` - Implements the `Student` class with fields: studentId, firstName, lastName,
  email, gpa, major, year. Includes constructors, getters/setters, `getFullName()`, `toString()`,
  `equals()`, `hashCode()`, and implements `Comparable<Student>` (compares by GPA desc, then name).

- `Course.java` - Implements `Course` with fields: courseCode, courseName, credits, instructor,
  maxEnrollment, prerequisites (ArrayList<String>). Methods: add/check prerequisites, getters/setters, `toString()`.

- `StudentManager.java` - Manages `ArrayList<Student>` with methods to add/remove/find students,
  list by major/year, honor students, average GPA, print table, and get unique majors.

- `CourseManager.java` - Manages `ArrayList<Course>` with add/find, list by instructor, print all,
  and `getAvailableCourses()` which checks prerequisites and capacity using `EnrollmentManager`.

- `Enrollment.java` - Represents an enrollment record (enrollmentId, studentId, courseCode, grade, semester),
  with grade-to-points conversion and `isPassing()`.

- `EnrollmentManager.java` - Manages `ArrayList<Enrollment>`: enroll/drop/find, list by student/course,
  assign grades (validates A/B/C/D/F), calculate student GPA (weighted by course credits),
  and capacity checks when enrolling.

- `ReportGenerator.java` - Utilities to print student, course, major, and honor-roll reports.

- `StudentManagementSystemMain.java` - Console application that creates `StudentManager`, `CourseManager`,
  and `EnrollmentManager`, populates sample data (10 students, 5 courses, multiple enrollments), demonstrates
  operations, and provides a simple interactive menu (add/remove/find students, add course, enroll, assign grade,
  calculate GPA, and generate reports).

Generic Utilities & Data Structures
----------------------------------
- `ArrayListUtils.java` - Generic utility methods:
  - `swap`, `findMax` (requires Comparable), `filter` (uses `java.util.function.Predicate`),
  - `reverse`, `merge`, number-bounded `sum`/`average`/`filterAbove`, and wildcard-based `sumNumbers`, `addNumbers`, `printList`.

- `GenericList.java` - Generic wrapper around `ArrayList<T>` with add/get/remove/size/isEmpty/clear/contains/getAll/addAll/addAllFrom.
  Bonus methods: `sort()` and `findMax()` when `T` implements `Comparable` (uses runtime checks).

- `GenericStack.java` - Stack implemented with `ArrayList<T>` (push/pop/peek/isEmpty/size/clear).

- `GenericQueue.java` - Queue implemented with `ArrayList<T>` (enqueue/dequeue/peek/isEmpty/size/clear).

- `Pair.java` - Generic pair `Pair<K,V>` with getters/setters, `toString()`, `equals()`, and `hashCode()`.

Demo Classes
------------
- `ArrayListOperationsDemo.java` - Demonstrates conversion between arrays and ArrayLists, subList behavior,
  sorting, and searching.
- `ArrayListVsArrayDemo.java` - Simple performance-ish comparison for building and accessing arrays vs ArrayLists.
- `GenericUtilsDemo.java` - Demonstrates `ArrayListUtils` methods (sum, average, filterAbove, findMax, filter).
- `GenericCollectionsDemo.java` - Demonstrates `GenericStack`, `GenericQueue`, and `Pair` usage.

Compilation and Running
-----------------------
From the workspace root (project containing `Codes` folder), compile and run with:

Windows PowerShell example:

cd "c:\Users\SaintJayYT\OneDrive\Codes\CISC 3130"
javac Codes/Labs/StudentManagementSystem/*.java
java Codes.Labs.StudentManagementSystem.GenericUtilsDemo
java Codes.Labs.StudentManagementSystem.GenericCollectionsDemo
java Codes.Labs.StudentManagementSystem.ArrayListOperationsDemo
java Codes.Labs.StudentManagementSystem.ArrayListVsArrayDemo

To run the interactive main application:

javac Codes/Labs/StudentManagementSystem/*.java
java Codes.Labs.StudentManagementSystem.StudentManagementSystemMain

Notes & Tips
------------
- File casing: Java convention is `Student.java` (class `Student`). The current file is `student.java` in this folder but
  contains the `Student` class. You may rename it to `Student.java` to match conventions and avoid case-sensitive issues on other OSes.
- The `StudentManagementSystemMain` starts an interactive console menu — use the numeric options to exercise features.
- All classes avoid external dependencies and use core Java (Collections and java.util.function.Predicate).
- Error handling: methods throw `IllegalArgumentException` or `IllegalStateException` for invalid operations (e.g., duplicate IDs, invalid grades, full course).

If you want, I can:
- Rename `student.java` to `Student.java` for conventional casing.
- Compile and run the main interactive app and capture sample output.
- Add unit tests for key classes.

Detailed Contents
-----------------
Brief description of each class (in `Codes.Labs.StudentManagementSystem`):

- `student.java` - Implements the `Student` class with fields: `studentId`, `firstName`, `lastName`, `email`, `gpa`, `major`, `year`.
  Includes constructors, getters/setters, `getFullName()`, `toString()`, `equals()`, `hashCode()`, and implements `Comparable<Student>` (compares by GPA descending, then last/first name).

- `Course.java` - Represents courses with `courseCode`, `courseName`, `credits`, `instructor`, `maxEnrollment`, and `prerequisites` (ArrayList<String>).
  Provides methods to add/check prerequisites and basic accessors.

- `StudentManager.java` - Manages `ArrayList<Student>` and provides methods to add/remove/find students, list by major/year, get honor students, compute average GPA, print a formatted table, and get unique majors.

- `CourseManager.java` - Manages `ArrayList<Course>` with add/find features, listing by instructor, printing all courses, and computing available courses for a student (checks prerequisites and capacity via `EnrollmentManager`).

- `Enrollment.java` - Data holder for enrollment records: `enrollmentId`, `studentId`, `courseCode`, `grade`, `semester`. Converts letter grades to grade points and reports pass/fail.

- `EnrollmentManager.java` - Manages `ArrayList<Enrollment>` and provides enroll/drop/find, list enrollments by student/course, assign grade (validates `A/B/C/D/F`), compute GPA weighted by course credits, and capacity checks.

- `ReportGenerator.java` - Utility methods to generate reports: student report, course report, major report, and honor roll report.

- `StudentManagementSystemMain.java` - Console application that instantiates managers, seeds sample data (10 students, 5 courses, multiple enrollments), demonstrates operations, and exposes a small interactive menu for users.

Generic utilities and demo classes:

- `ArrayListUtils.java` - Generic utility methods: `swap`, `findMax`, `filter` (uses `Predicate`), `reverse`, `merge`, numeric `sum`/`average`/`filterAbove`, and wildcard methods (`sumNumbers`, `addNumbers`, `printList`).
- `GenericList.java` - Generic wrapper over `ArrayList<T>` with add/get/remove/size/isEmpty/clear/contains/getAll/addAll/addAllFrom, plus `sort()` and `findMax()` (runtime checks for `Comparable`).
- `GenericStack.java` / `GenericQueue.java` - Stack and Queue implementations using `ArrayList<T>`.
- `Pair.java` - Generic `Pair<K,V>` with equality and hashing.
- Demo classes: `ArrayListOperationsDemo`, `ArrayListVsArrayDemo`, `GenericUtilsDemo`, `GenericCollectionsDemo` demonstrate conversions, sorting, subList behavior, basic performance checks, and generics usage.

How to compile and run
----------------------
From the workspace root (the folder that contains `Codes`):

PowerShell / CMD example:

cd "c:\Users\SaintJayYT\OneDrive\Codes\CISC 3130"
javac Codes/Labs/StudentManagementSystem/*.java
java Codes.Labs.StudentManagementSystem.GenericUtilsDemo
java Codes.Labs.StudentManagementSystem.GenericCollectionsDemo
java Codes.Labs.StudentManagementSystem.ArrayListOperationsDemo
java Codes.Labs.StudentManagementSystem.ArrayListVsArrayDemo

To run the interactive main application:

javac Codes/Labs/StudentManagementSystem/*.java
java Codes.Labs.StudentManagementSystem.StudentManagementSystemMain

Design decisions
----------------
- Use `ArrayList` throughout for simplicity and to demonstrate collection operations (add/remove/get/size/subList).
- `Student` equality is based on `studentId` (assumed unique). Hashing uses `studentId`.
- `Comparable<Student>` orders students by GPA descending so utilities like `findMax` return the highest GPA student by default.
- `EnrollmentManager` uses simple enrollment id generation (`E` + sequential number) and checks capacity using `Course.getMaxEnrollment()`.
- Validation: GPA range (0.0–4.0) and year (1–4) validated in `Student` setters; grades validated in `EnrollmentManager`.
- Reports are implemented as simple console printers in `ReportGenerator` for clarity and ease of extension.

Challenges encountered
---------------------
- Deciding how to represent prerequisites and checking them: I used `ArrayList<String>` of course codes and checked that a student has a passing grade for each prerequisite (from enrollments).
- Enrollment ID uniqueness: I used a simple sequential scheme which is fine for the demo but would need a stronger approach in a concurrent or persistent system.
- File naming / casing on Windows: the folder contains `student.java` with class `Student` which works on Windows (case-insensitive) but can cause portability issues on case-sensitive systems. Renaming to `Student.java` is recommended.

What I learned about ArrayLists and generics
------------------------------------------
- ArrayLists are dynamic: they grow/shrink and provide convenient methods (`add`, `remove`, `get`, `size`, `contains`, `subList`, `toArray`).
- `subList()` returns a view of the original list; modifications to the view can affect the original. Creating a new `ArrayList<>(subList)` makes an independent copy.
- Generics provide type safety at compile time and reduce casts. Wildcards (`? extends`, `? super`) are essential for flexible APIs: upper-bounded for read-only numeric processing, lower-bounded for write operations.
- Bounded generics (`<T extends Number>`) and multiple bounds (`<T extends Number & Comparable<T>>`) enable reusable numeric utilities while preserving type constraints.

ArrayList vs Array (based on experience)
---------------------------------------
- Flexibility: `ArrayList` is resizable and supports easy insertion/removal. Arrays have fixed size and require manual resizing/copying.
- Performance: arrays can be slightly faster for raw indexed access and lower memory overhead; ArrayList has minor overhead for bounds checking and internal resizing.
  In small-scale demos the difference is negligible; in large-scale/benchmarking you'd measure specific workloads.
- Convenience: `ArrayList` integrates with Collections utilities and algorithms (`Collections.sort`, `Collections.binarySearch`). Arrays require `Arrays` helpers and manual management.
- Use arrays when working with fixed-size, performance-critical inner loops; use `ArrayList` for typical application-level code where convenience and clarity matter.

If you want, I can:
- Rename `student.java` to `Student.java` for conventional casing.
- Compile and run the interactive main app and capture sample output.
- Add unit tests or refactor ID generation.

