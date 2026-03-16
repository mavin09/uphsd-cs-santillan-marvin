/**
 * =====================================================
 * Student Name    : Marvin Santillan
 * Course          : Math 101 — Linear Algebra
 * Assignment      : Programming Assignment 1 — 3x3 Matrix Determinant Solver
 * School          : University of Perpetual Help System DALTA, Molino Campus
 * Date            : 03-16-2026
 * GitHub Repo     : https://github.com/mavin09/uphsd-cs-santillan-marvin
 *
 * Description:
 *   This program computes the determinant of a hardcoded 3x3 matrix assigned
 *   to Santillan for Math 101. The solution is computed using cofactor
 *   expansion along the first row. Each intermediate step (2x2 minor,
 *   cofactor term, running sum) is printed to the console in a readable format.
 * =====================================================
 */

public class eterminant_solver {

    // Method to print the matrix
    public static void printMatrix(int[][] matrix) {
        System.out.println("  | " + matrix[0][0] + "   " + matrix[0][1] + "   " + matrix[0][2] + " |");
        System.out.println("  | " + matrix[1][0] + "   " + matrix[1][1] + "   " + matrix[1][2] + " |");
        System.out.println("  | " + matrix[2][0] + "   " + matrix[2][1] + "   " + matrix[2][2] + " |");
    }

    // Method that computes a 2x2 determinant (minor)
    public static int computeMinor(int a, int b, int c, int d) {
        return (a * d) - (b * c);
    }

    // Method that performs the cofactor expansion
    public static int solveDeterminant(int[][] m) {

        System.out.println("\nExpanding along Row 1 (cofactor expansion):\n");

        // Compute minors
        int m11 = computeMinor(m[1][1], m[1][2], m[2][1], m[2][2]);
        System.out.println("  Step 1 — Minor M11: det([" + m[1][1] + "," + m[1][2] + "],[" + m[2][1] + "," + m[2][2] + "]) = "
                + "(" + m[1][1] + "×" + m[2][2] + ") - (" + m[1][2] + "×" + m[2][1] + ") = " + m11);

        int m12 = computeMinor(m[1][0], m[1][2], m[2][0], m[2][2]);
        System.out.println("  Step 2 — Minor M12: det([" + m[1][0] + "," + m[1][2] + "],[" + m[2][0] + "," + m[2][2] + "]) = "
                + "(" + m[1][0] + "×" + m[2][2] + ") - (" + m[1][2] + "×" + m[2][0] + ") = " + m12);

        int m13 = computeMinor(m[1][0], m[1][1], m[2][0], m[2][1]);
        System.out.println("  Step 3 — Minor M13: det([" + m[1][0] + "," + m[1][1] + "],[" + m[2][0] + "," + m[2][1] + "]) = "
                + "(" + m[1][0] + "×" + m[2][1] + ") - (" + m[1][1] + "×" + m[2][0] + ") = " + m13);

        // Cofactors
        int c11 = m[0][0] * m11;
        int c12 = -m[0][1] * m12;
        int c13 = m[0][2] * m13;

        System.out.println("\n  Cofactor C11 = (+1) × " + m[0][0] + " × " + m11 + " = " + c11);
        System.out.println("  Cofactor C12 = (-1) × " + m[0][1] + " × " + m12 + " = " + c12);
        System.out.println("  Cofactor C13 = (+1) × " + m[0][2] + " × " + m13 + " = " + c13);

        int determinant = c11 + c12 + c13;

        System.out.println("\n  det(M) = " + c11 + " + (" + c12 + ") + " + c13);

        return determinant;
    }

    public static void main(String[] args) {

        // Hardcoded matrix assigned to the student
        int[][] matrix = {
                {5, 2, 6},
                {3, 4, 1},
                {2, 3, 5}
        };

        System.out.println("===================================================");
        System.out.println("  3x3 MATRIX DETERMINANT SOLVER");
        System.out.println("  Student: Marvin Santillan");
        System.out.println("  Assigned Matrix:");
        System.out.println("===================================================");

        printMatrix(matrix);

        System.out.println("===================================================");

        int det = solveDeterminant(matrix);

        System.out.println("\n===================================================");
        System.out.println("  ✓  DETERMINANT = " + det);
        System.out.println("===================================================");

        if (det == 0) {
            System.out.println("The matrix is SINGULAR — it has no inverse.");
        }
    }
}