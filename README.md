# Advent of Code – Kotlin Solutions

## Overview

This project contains solutions to three challenges from **Advent of Code 2020**. The primary goal was to practice problem-solving, functional programming concepts, and Kotlin fundamentals by implementing efficient algorithms for different programming challenges.

The application is a simple console program that reads input data from text files located in the project's resources directory.

---

## Features

- Solutions for multiple Advent of Code 2020 challenges
- Console-based Kotlin application
- Reads puzzle input from resource files
- Functional programming approach
- File I/O operations
- Clean and modular project structure

---

## Tech Stack

- Kotlin
- Gradle
- IntelliJ IDEA
- File I/O
- Functional Programming
- Basic Algorithms and Data Structures

---

## Project Structure

```text
src
├── main
│   ├── kotlin
│   │   ├── Main.kt
│   │   ├── Day01.kt
│   │   ├── Day02.kt
│   │   └── Day06.kt
│   └── resources
│       ├── day01.txt
│       ├── day02.txt
│       └── day06.txt
```

---

## Challenges

### Day 1 – Report Repair

The program searches for numbers in the input file whose sum equals **2020**.

- **Part A** – Finds two numbers that sum to 2020 and returns their product.
- **Part B** – Finds three numbers that sum to 2020 and returns their product.

---

### Day 2 – Password Philosophy

Each input line contains a password policy and a password.

- **Part A** – Verifies whether a character appears within a specified range in the password.
- **Part B** – Verifies whether the character appears in exactly one of two specified positions.

The application counts the number of valid passwords.

---

### Day 6 – Custom Customs

The input consists of groups of people and their answers to questions (`a-z`).

- **Part A** – Counts questions where **at least one person** answered "yes".
- **Part B** – Counts questions where **everyone in the group** answered "yes".

The results are summed across all groups.

---

## Getting Started

### Requirements

- JDK 17 or later
- Gradle

### Run

```bash
./gradlew run
```

Or execute the application directly from IntelliJ IDEA.

---

## Learning Objectives

This project was created to practice:

- Kotlin fundamentals
- Functional programming
- Problem solving
- File I/O
- Algorithm implementation
- Basic data structures
- Working with Gradle projects

---

## Application Output

<p align="center">
  <img src="docs/console_output_aoc_kotlin.png" alt="Advent of Code Kotlin Console Output">
  <br>
  <em>Example of the console output produced when the application executes the Advent of Code challenges.</em>
</p>

---

## Source

The programming challenges are from **Advent of Code 2020**.

https://adventofcode.com/2020

---

## Contact

**Igor Gomes**  
DevOps Engineer | Java Developer

**Email:** [igor.gomes.u@gmail.com](mailto:igor.gomes.u@gmail.com)  
**LinkedIn:** [Igor Gomes](https://www.linkedin.com/in/igor-gomes-5b6184290)