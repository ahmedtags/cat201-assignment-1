# CAT201 - Software Engineering (Assignment 1)

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Language" />
  <img src="https://img.shields.io/badge/Course-CAT201-24292e?style=for-the-badge" alt="Course" />
  <a href="https://github.com/ahmedtags">
    <img src="https://img.shields.io/badge/Profile-ahmedtags-D9A34A?style=for-the-badge&logo=github&logoColor=white" alt="Profile" />
  </a>
  <a href="https://blxman-37fy.vercel.app/">
    <img src="https://img.shields.io/badge/Portfolio-blxman--37fy-0A66C2?style=for-the-badge&logo=googlechrome&logoColor=white" alt="Portfolio" />
  </a>
</p>

---

This repository contains the Java implementation for **CAT201: Software Engineering - Assignment 1** (Academic Session 2024/2025) at Universiti Sains Malaysia (USM).

## Course Details
- **Course Code:** CAT201
- **Course Name:** Software Engineering
- **Semester:** Year 2 Course

---

## Assignment Overview

The assignment is an introductory Java Object-Oriented Programming (OOP) exercise:
1. **Class Design:** Creating a `Book` class with properties and methods.
2. **Encapsulation:** Using private fields with public getters/setters.
3. **Main Program:** Demonstrating instantiation, method calls, and object behavior in `Main.java`.

---

## What I Did
- Designed the `Book` class in [`src/book.java`](src/book.java) with core attributes (title, author, ISBN, price etc.).
- Wrote the `Main` driver class in [`src/Main.java`](src/Main.java) to demonstrate object creation and method invocations.
- Project structured as an IntelliJ IDEA Java project.

---

## Tools & Tech Stack
- **Language:** Java (OOP)
- **IDE:** IntelliJ IDEA

---

## How to Run

1. Open the project in IntelliJ IDEA (or any Java IDE).
2. Navigate to `src/Main.java`.
3. Run `Main.java` directly from the IDE or compile from terminal:
   ```bash
   javac src/book.java src/Main.java
   java -cp src Main
   ```

---

## 📸 Sample Output

```
=== CAT201 Assignment 1: Java OOP Demo ===
Book Details:
  Title:  Clean Code
  Author: Robert C. Martin
  ISBN:   978-0132350884
  Price:  $42.99

Updating price of the book using setter...
Book Details:
  Title:  Clean Code
  Author: Robert C. Martin
  ISBN:   978-0132350884
  Price:  $39.99
===========================================
```
