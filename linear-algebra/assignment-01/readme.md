# 3×3 Matrix Determinant Solver

## Student Information

Name: Rea Santillan
Course: Math 101 — Linear Algebra
School: University of Perpetual Help System DALTA – Molino Campus
Assignment: Programming Assignment 1 – 3×3 Matrix Determinant Solver
Github Repo : https://github.com/mavin09/uphsd-cs-santillan-marvin

---

## Problem Logic
The program begins by defining a fixed 3×3 matrix assigned to the student. It then computes the determinant using the **cofactor expansion method along the first row**, where each element of the first row is multiplied by the determinant of its corresponding 2×2 minor matrix. The minors are calculated using the formula (ad - bc). After computing the minors and applying the correct cofactor signs (+ − +), the results are added together to obtain the final determinant. Finally, the program displays the intermediate steps and the resulting determinant of the matrix.


# Assigned Matrix

[
M =
\begin{bmatrix}
5 & 2 & 6 \
3 & 4 & 1 \
2 & 3 & 5
\end{bmatrix}
]

Matrix form:

```
[5,2,6
 3,4,1
 2,3,5]
```

---

# Determinant Result

Final Determinant:

```
det(M) = 65
```

---

# How to Run the JavaScript Program

1. Install Node.js
2. Open terminal inside the project folder
3. Run the command:

```
node determinant_solver.js
```

---

# How to Run the Java Program

Compile:

```
javac DeterminantSolver.java
```

Run:

```
java DeterminantSolver
```

---

# Sample Output

```
3x3 MATRIX DETERMINANT SOLVER
Student: Rea Santillan

| 5  2  6 |
| 3  4  1 |
| 2  3  5 |

Step 1 — Minor M11 = 17
Step 2 — Minor M12 = 13
Step 3 — Minor M13 = 1

Cofactor C11 = 85
Cofactor C12 = -26
Cofactor C13 = 6

det(M) = 65
```

---
