# CPSC 2232 – Class Lab 3: RPN Expressions

## Overview

In class we developed code for a **Generic Stack**. The classes were `Node`, `StackArray`, and `StackRef`, as well as the `Stack` interface. All were generic and use the `<T>` type parameter.

We also developed the algorithm (logic) to process **Reverse Polish Notation (RPN)** expressions, such as `2 3 +` or `2 3 4 + * 2 *`.

---

## Operators

The operators `+`, `-`, and `*` will always return integer values given integer expressions. Your `/` and `^` operators should also return integer expressions.

> **Note:** You are likely to use the `Math.pow` method to implement the `^` operator. Be aware that it returns a result of type `double`.

---

## Requirements

Use the `Stack` interface and the `Node` and `StackRef` classes in a new project called **RPN**. You will add a client program to read the data file below, which produces the specified output.

### Processing Logic

1. Read the input file **line by line** as a `String`.
2. Use the `String.split()` method to break each line into an array of `String` tokens.
   - Example: `"12 6 / 4 * 4 +"` produces an array of **7 String tokens**.
3. For each token, determine whether it is an **operator** or an **operand**:
   - Create a `Set<String>` of all possible operators and use `.contains()` to check.
   - If the token is an **operand** (integer), push it onto the stack.
   - If the token is an **operator**, pop two operands, apply the operation, and push the result.
4. Choose your stack type parameter `<T>`:
   - Push as `Stack<String>` and convert using `Integer.parseInt()` after popping, **or**
   - Convert first with `Integer.parseInt()` and push as `Stack<Integer>`.

> All lines in the sample data file are valid. You do **not** need to handle bad input in this lab.

---

## Data File

```
2 3 4 + +
12 6 / 4 * 4 +
2 2 3 3 * * *
7 5 / 5 + 17 -
4 3 - 5 6 + 4 * -
1 1 + 3 * 4 - 10 ^
```

---

## Expected Output

```
Line: 2 3 4 + +
Result: 9

Line: 12 6 / 4 * 4 +
Result: 12

Line: 2 2 3 3 * * *
Result: 36

Line: 7 5 / 5 + 17 -
Result: -11

Line: 4 3 - 5 6 + 4 * -
Result: -43

Line: 1 1 + 3 * 4 - 10 ^
Result: 1024
```
