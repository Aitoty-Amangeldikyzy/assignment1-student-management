# Assignment 1: Object-Oriented Student Management System

**Course:** Object-Oriented Programming (Java), Astana IT University

**Author:** Aitoty Amangeldikyzy

**Group:** BDA - 2606

## A. Project Overview

This project is a small student management system written in Java. It models students and a course that contains them, and it processes an array of students to compute statistics.

The project consists of three classes:

- `Student` stores personal and academic data of one student.
- `Course` stores a course name, an instructor and an array of `Student` objects.
- `Main` is the driver program: it creates objects, modifies them, prints results and processes an array of students.

Topics from the lectures used in the project:

- data types, variables, conditions, loops and arrays (including arrays of objects);
- classes, objects, constructors, methods and fields;
- encapsulation: all fields are `private` and accessed only through getters and setters;
- validation in setters (error handling for invalid data and wrong indexes);
- composition: a `Course` contains an array of `Student` objects;
- `static` methods for array processing in `Main`.

## B. Class Descriptions

### Student

Private fields: `name`, `id`, `major`, `gpa`, `credits`.

Constructor `Student(String name, int id, String major)` sets name, id and major and initializes `gpa = 0.0` and `credits = 0`.

Methods:

- getters and setters for all fields; setters validate input (name and major must not be empty, id must be positive, GPA must be between 0.0 and 4.0, credits must not be negative);
- `addCredits(int c)` increases the total credits (negative values are rejected);
- `updateGPA(double newGPA)` sets a new GPA;
- `isHonors()` returns `true` if GPA is 3.5 or higher;
- `toString()` returns a text representation of the student.

### Course

Private fields: `courseName`, `instructor`, `students[]`.

Constructor `Course(String courseName, String instructor, int size)` creates an array of `Student` of the given size.

Methods:

- `addStudent(Student s, int index)` inserts a student into the array and checks that the student is not null and the index is valid;
- `courseAverageGPA()` calculates the average GPA of enrolled students (empty slots are ignored);
- `highestCreditStudent()` returns the student with the most credits;
- `toString()` returns a summary of the course.

**Composition:** `Course` has a `Student[]` field, so a course "has" students. The students exist independently and are only referenced by the course.

### Main

The driver program creates five students, changes their GPA and credits, prints them, creates a `Course`, inserts the students and prints the highest-credit student and the average GPA. It also demonstrates error handling and contains three static methods for array processing:

```java
static Student getTopStudent(Student[] arr)  // student with the highest GPA
static int countHonors(Student[] arr)        // number of honors students
static int totalCredits(Student[] arr)       // total credits of all students
```

## C. How to Compile and Run

From the command line (in the project folder):

```
cd src
javac *.java
java Main
```

Or run `Main.java` in IntelliJ IDEA (JDK 21).

## D. Screenshots

Program output:

![Program output](docs/screenshots/output.png)

## E. Reflection

In this assignment I learned how to design a program with classes and objects. I practiced writing constructors,  using arrays of objects, and building a composition where a Course contains Student objects. I also learned the basic Git workflow: creating commits step by step, and publishing the project to GitHub.

The hardest part was the setup and Git: installing the tools, working with the terminal and fixing mistakes in commits. It was unusual for me to work with development tools like this, and because of my lack of experience I found this assignment quite hard at first. However, step by step I learned how to create a project, make commits and publish it to GitHub.

Encapsulation makes the code safer: because the fields are private, other classes cannot set an invalid GPA like 5.0 directly, and all checks are in one place, the setters. It also makes the code easier to change, because the inside of a class can be modified without breaking the rest of the program.