/**
 * =====================================================
 * Student Name    : Rea Santillan
 * Course          : Math 101 — Linear Algebra
 * Assignment      : Programming Assignment 1 — 3x3 Matrix Determinant Solver
 * School          : University of Perpetual Help System DALTA, Molino Campus
 * Date            : March 2026
 * Runtime         : Node.js (run with: node determinant_solver.js)
 *
 * Description:
 * This program calculates the determinant of a 3x3 matrix using
 * cofactor expansion along the first row. Each step of the
 * computation is printed to the console including the minors,
 * cofactors, and the final determinant value.
 * =====================================================
 */


// ─────────────────────────────────────────────
// SECTION 1 — Matrix Declaration
// Hardcoded matrix assigned to the student
// ─────────────────────────────────────────────
const matrix = [
  [5, 2, 6],
  [3, 4, 1],
  [2, 3, 5]
];


// ─────────────────────────────────────────────
// SECTION 2 — Print Matrix
// Displays the matrix in a clean formatted style
// ─────────────────────────────────────────────
function printMatrix(m) {
  console.log("Assigned Matrix:\n");

  m.forEach(row => {
    console.log(`|  ${row[0]}   ${row[1]}   ${row[2]}  |`);
  });

  console.log("\n");
}


// ─────────────────────────────────────────────
// SECTION 3 — Compute 2x2 Minor
// Formula: ad − bc
// ─────────────────────────────────────────────
function computeMinor(a, b, c, d) {
  return (a * d) - (b * c);
}


// ─────────────────────────────────────────────
// SECTION 4 — Determinant Solver
// Uses cofactor expansion along Row 1
// ─────────────────────────────────────────────
function solveDeterminant(m) {

  console.log("=======================================");
  console.log(" 3x3 MATRIX DETERMINANT SOLVER");
  console.log(" Student: Rea Santillan");
  console.log("=======================================\n");

  printMatrix(m);

  console.log("Expanding along Row 1:\n");


  // Minor M11
  const m11 = computeMinor(m[1][1], m[1][2], m[2][1], m[2][2]);
  console.log(`Step 1 — Minor M11: det([4,1],[3,5]) = (4×5) - (1×3) = ${m11}`);


  // Minor M12
  const m12 = computeMinor(m[1][0], m[1][2], m[2][0], m[2][2]);
  console.log(`Step 2 — Minor M12: det([3,1],[2,5]) = (3×5) - (1×2) = ${m12}`);


  // Minor M13
  const m13 = computeMinor(m[1][0], m[1][1], m[2][0], m[2][1]);
  console.log(`Step 3 — Minor M13: det([3,4],[2,3]) = (3×3) - (4×2) = ${m13}\n`);


  // Cofactors
  const c11 = 1 * m[0][0] * m11;
  const c12 = -1 * m[0][1] * m12;
  const c13 = 1 * m[0][2] * m13;

  console.log(`Cofactor C11 = (+1) × ${m[0][0]} × ${m11} = ${c11}`);
  console.log(`Cofactor C12 = (-1) × ${m[0][1]} × ${m12} = ${c12}`);
  console.log(`Cofactor C13 = (+1) × ${m[0][2]} × ${m13} = ${c13}\n`);


  const determinant = c11 + c12 + c13;

  console.log(`det(M) = ${c11} + (${c12}) + ${c13}\n`);

  console.log("=======================================");
  console.log(`DETERMINANT = ${determinant}`);
  console.log("=======================================\n");


  // Singular check
  if (determinant === 0) {
    console.log("The matrix is SINGULAR — it has no inverse.");
  }
}


// Run program
solveDeterminant(matrix);