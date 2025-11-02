# Student Profile Exercise

Blitz Academy is preparing name cards for an open day. Each card must show exactly one line with a student's name, age, and grade. Errors keep happening: empty names, negative ages, missing grades — and the printer wastes card stock.

Your task is to build a tiny, reliable profile module so the secretary can enter student details once, keep them safe, and print a clean line for each card.

## Requirements

- A student has three pieces of information: name, age, grade level. These must be valid when created.
- Once created, the details are not modified directly from outside.
- The system can print one neat line per student:
  ```
  Name: Alice | Age: 11 | Grade: Year 1
  ```
- A small demo should create a few students and print their lines so everyone can preview the format.

## What to Build

- A `Student` class that encapsulates data with private fields and exposes read-only access (getters).
- A constructor that validates input; invalid input should immediately fail with an informative exception.
- A `printProfile()` method that returns a single formatted line.
- A `Demo` program that creates at least three valid students and prints their profiles.

## Building the Project

To compile the project (without running tests):

```bash
mvn -q -DskipTests package
```

To compile and run tests (if tests are added):

```bash
mvn test
```

## Grading

Feedback is given once you create a pull request to main

- Student class exists with proper encapsulation (private fields)
- Constructor validates input and throws `IllegalArgumentException` for invalid data
- Getters are implemented (no setters)
- `printProfile()` method returns correctly formatted string
- Constructor signature is correct: `public Student(String name, int age, String gradeLevel)`
- Methods are properly implemented (not throwing `UnsupportedOperationException`)
- Package structure is correct (`nl.blitz.oop.student`)
- No public mutable fields
- Demo creates at least three students and prints their profiles using `printProfile()`

**Note**: CodeRabbit.yaml checks for structural correctness and coding standards. It does NOT provide the solution or verify numeric correctness of calculations.

## Project Structure

```
src/main/java/nl/blitz/oop/student/
├── Student.java   (student class with validation and encapsulation)
└── Demo.java      (demonstration program)

