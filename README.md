# Student Performance Report Generator (Java)

## Overview

This project is a simple **Java console application** designed to
generate a formatted student performance table similar to the one found
in the provided sample screenshot.\
It uses **basic Java concepts only**, including:

-   Variables\
-   `Scanner` for input\
-   Arithmetic operations\
-   `System.out.println()` for structured output\
-   No arrays\
-   No loops\
-   No advanced libraries

This design makes the program perfect for beginners and ideal for class
assignments where only Java fundamentals are allowed.

------------------------------------------------------------------------

## School Information Used in This Project

**School Name:** G Ronald Regan High School\
**Teacher:** Mr. Paul Swatz\
**Grade:** 10\
**Year:** 2018

------------------------------------------------------------------------

## Student Records Used in the Output

Below are the actual students included in the Java program:

1.  **Alice Arnold** -- English 78, Math 85, History 74, Geography 81,
    Science 79, Programming 90\
2.  **Cory Brown** -- English 65, Math 72, History 69, Geography 70,
    Science 68, Programming 74\
3.  **Sean Douglas** -- English 92, Math 88, History 90, Geography 84,
    Science 89, Programming 94\
4.  **Pete Douglas** -- English 58, Math 61, History 55, Geography 60,
    Science 62, Programming 59\
5.  **Mary Fleming** -- English 81, Math 79, History 83, Geography 77,
    Science 82, Programming 80\
6.  **Joel Jacob** -- English 73, Math 68, History 70, Geography 72,
    Science 75, Programming 69\
7.  **Jeramy Ghouse** -- English 89, Math 94, History 91, Geography 90,
    Science 93, Programming 95\
8.  **Hansie Holder** -- English 55, Math 49, History 52, Geography 57,
    Science 60, Programming 54\
9.  **Loyola Ingenious** -- English 76, Math 82, History 80, Geography
    78, Science 79, Programming 85\
10. **Gary Jackson** -- English 69, Math 72, History 71, Geography 70,
    Science 68, Programming 73\
11. **Rusell Jacobson** -- English 84, Math 87, History 85, Geography
    83, Science 86, Programming 88\
12. **Dustan Kellart** -- English 91, Math 95, History 92, Geography 93,
    Science 94, Programming 96

------------------------------------------------------------------------

## How the Java Code Works

### 1. **Input Section**

The code uses `Scanner` to collect inputs for: - Student name\
- Individual subject marks\
- Any optional user-defined fields

Because **no arrays or loops** are allowed, each student has their own
set of variables:

``` java
String student1Name;
int eng1, math1, hist1, geo1, sci1, prog1;
```

This pattern repeats for all 12 students.

------------------------------------------------------------------------

### 2. **Processing Section**

For each student, the program calculates: - **Total marks** -
**Average** - **Status (PASS/FAIL)** - **Grade**

#### Example:

``` java
int total1 = eng1 + math1 + hist1 + geo1 + sci1 + prog1;
double average1 = total1 / 6.0;
```

Grades follow a standard grading scale (example): - 80--100 → A\
- 70--79 → B\
- 60--69 → C\
- 50--59 → D\
- Below 50 → E

------------------------------------------------------------------------

### 3. **Output Section**

The program prints all data using **formatted println statements**:

-   Table header\
-   Student data line-by-line\
-   Totals and averages\
-   Final report summary

Everything is aligned using:

``` java
System.out.println("Name      English  Math  History  Geo  Science  Prog  Total  Avg  Grade");
```

Spacing is done manually (since loops and arrays are not allowed).

------------------------------------------------------------------------

## Example Output Preview

    G Ronald Regan High School
    Teacher: Mr. Paul Swatz
    Grade: 10      Year: 2018
    -----------------------------------------------------------
    STUDENT PERFORMANCE REPORT
    -----------------------------------------------------------
    Alice Arnold        78  85  74  81  79  90   487   81.2   B
    ...

------------------------------------------------------------------------

## How to Run the Program

1.  Install **JDK 8 or later**
2.  Open any Java environment:
    -   VS Code\
    -   IntelliJ IDEA\
    -   BlueJ\
    -   NetBeans\
    -   Online Java compiler\
3.  Create a new file named:

```{=html}
<!-- -->
```
    StudentReport.java

4.  Paste the Java code provided by your instructor (the version labeled
    **A Version**).
5.  Compile:

```{=html}
<!-- -->
```
    javac StudentReport.java

6.  Run:

```{=html}
<!-- -->
```
    java StudentReport

------------------------------------------------------------------------

## Purpose of This Project

This project helps students learn:

-   How to collect user input\
-   How to structure Java variables\
-   How to compute totals and averages\
-   How to display professional tabular reports\
-   How to apply basic grading logic without arrays or loops

It is designed to build core Java fundamentals **before moving to
advanced concepts** like OOP, arrays, methods, classes, and data
structures.

------------------------------------------------------------------------

## Author

Project created for academic demonstration purposes.\
All student names and marks were provided in the assignment
instructions.
