
/*
 * Name: Sebastian
 * Date: December 6, 2026
 * Assignment: Module 1 Integer vs. Floating-Point Numbers
 * GitHub Repository: https://github.com/sebguy-coder/csd-320
 * Demonstrate the difference between integer and
 * floating-point calculations in Java.
 *
 * 
 *
 * DISCUSSION:
 *
 * The floating-point result is about 3.2837, while the
 * integer result is 4.
 *
 * This happens because floating-point division keeps decimal
 * values, while integer division removes the decimal portion.
 *
 * Floating-point numbers are best for this calculation because
 * they provide a more accurate result.
 */

public class FloatingPointInteger {

    public static void main(String[] args) {

        // Calculate the expression using floating-point numbers.
        double floatingPointResult = 4 * (
                1.0 - 1.0 / 3.0 + 1.0 / 5.0
                - 1.0 / 7.0 + 1.0 / 9.0
                - 1.0 / 11.0 + 1.0 / 13.0
        );

        // Calculate the expression using integer numbers.
        int integerResult = 4 * (
                1 - 1 / 3 + 1 / 5
                - 1 / 7 + 1 / 9
                - 1 / 11 + 1 / 13
        );

        // Display the floating-point equation and calculated result.
        System.out.println("FLOATING-POINT CALCULATION");
        System.out.println("4 x (1.0 - 1.0/3.0 + 1.0/5.0"
                + " - 1.0/7.0 + 1.0/9.0 - 1.0/11.0 + 1.0/13.0)");
        System.out.println("Result: " + floatingPointResult);

        System.out.println();

        // Display the integer equation and calculated result.
        System.out.println("INTEGER CALCULATION");
        System.out.println("4 x (1 - 1/3 + 1/5 - 1/7"
                + " + 1/9 - 1/11 + 1/13)");
        System.out.println("Result: " + integerResult);
    }
}
