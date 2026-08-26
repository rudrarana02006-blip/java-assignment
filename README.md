# Java Assignment – Packages, Interfaces, Lambdas & Exceptions

A complete Java assignment covering three major sections:

- **Section 1** – Defining, Implementing, and Importing Packages
- **Section 2** – Interfaces, Functional Interfaces & Lambda Expressions
- **Section 3** – Errors and Exception Handling

---

## 📁 Project Structure

```
src/
├── utilities/
│   └── MathUtils.java            # Task 1 – utilities package
├── shapes/
│   ├── Shape.java                # Task 2 – Shape interface
│   ├── Circle.java               # Task 2 – Circle implements Shape
│   └── Rectangle.java            # Task 2 – Rectangle implements Shape
│
├── Task1_MathUtilsDemo.java      # Demo for Task 1
├── Task2_ShapesDemo.java         # Demo for Task 2
├── Task3_ArrayListDemo.java      # Task 3 – java.util.ArrayList
├── Task4_CalculatorLambda.java   # Task 4 – Functional Interface + Lambda
├── Task5_SortDescending.java     # Task 5 – Sort strings descending (lambda)
├── Task6_MethodReference.java    # Task 6 – Method reference (static)
├── Task7_TryCatchFinally.java    # Task 7 – try-catch vs try-catch-finally
├── Task8_InvalidAgeException.java# Task 8 – Custom exception
├── Task9_LoggingException.java   # Task 9 – Custom exception + logging to file
└── Task10_FactorialThrowThrows.java # Task 10 – throw & throws
```

---

## 📋 Task Summary

| # | Topic | File |
|---|-------|------|
| 1 | `utilities` package with `MathUtils.add()` | `utilities/MathUtils.java`, `Task1_MathUtilsDemo.java` |
| 2 | `shapes` package – `Shape` interface, `Circle`, `Rectangle` | `shapes/`, `Task2_ShapesDemo.java` |
| 3 | `java.util.ArrayList` to store and display integers | `Task3_ArrayListDemo.java` |
| 4 | `@FunctionalInterface` `Calculator` with lambda for add/sub/mul | `Task4_CalculatorLambda.java` |
| 5 | Sort `List<String>` in descending order using lambda | `Task5_SortDescending.java` |
| 6 | Method reference (`ClassName::staticMethod`) for squaring | `Task6_MethodReference.java` |
| 7 | `try-catch` vs `try-catch-finally` with `ArithmeticException` | `Task7_TryCatchFinally.java` |
| 8 | Custom `InvalidAgeException` thrown when age < 18 | `Task8_InvalidAgeException.java` |
| 9 | `InvalidAgeException` + error logged to file via `java.util.logging` | `Task9_LoggingException.java` |
| 10 | `throw` and `throws` – factorial with negative-number guard | `Task10_FactorialThrowThrows.java` |

---

## 🚀 How to Compile & Run

Make sure you are inside the `src/` directory.

### Compile all files
```bash
cd src
javac utilities/MathUtils.java shapes/Shape.java shapes/Circle.java shapes/Rectangle.java *.java
```

### Run individual tasks
```bash
java Task1_MathUtilsDemo
java Task2_ShapesDemo
java Task3_ArrayListDemo
java Task4_CalculatorLambda
java Task5_SortDescending
java Task6_MethodReference
java Task7_TryCatchFinally
java Task8_InvalidAgeException
java Task9_LoggingException
java Task10_FactorialThrowThrows
```

> **Task 9** creates an `age_errors.log` file in the current directory with all logged errors.

---

## 🔑 Key Concepts Covered

- **Packages** – `package` declaration, `import`, package-level access
- **Interfaces** – `implements`, method contracts, polymorphism
- **Functional Interface** – `@FunctionalInterface`, single abstract method
- **Lambda Expressions** – inline anonymous function implementations
- **Method References** – `ClassName::staticMethod` syntax
- **Exception Handling** – `try`, `catch`, `finally`, `throw`, `throws`
- **Custom Exceptions** – extending `Exception`, custom messages
- **Logging** – `java.util.logging.Logger`, `FileHandler`, `SimpleFormatter`
