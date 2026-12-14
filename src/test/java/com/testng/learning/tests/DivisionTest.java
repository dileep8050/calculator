
package com.testng.learning.tests;

import com.testng.learning.base.BaseTest;
import com.testng.learning.utils.TestLogger;
import org.testng.annotations.Test;

public class DivisionTest extends BaseTest {

    // ==============================
    // POSITIVE TEST CASES
    // ==============================

    @Test(groups = "positive")
    public void verifyDivision() {

        int actual = calculator.get().divide(20, 5);

        TestLogger.verifyResult(
                "a = 20, b = 5",
                4,
                actual
        );
    }

    @Test(groups = "positive")
    public void verifyDivisionWithZeroNumerator() {

        int actual = calculator.get().divide(0, 5);

        TestLogger.verifyResult(
                "a = 0, b = 5",
                0,
                actual
        );
    }

    // ==============================
    // NEGATIVE TEST CASES
    // ==============================

    @Test(groups = "negative")
    public void verifyDivisionWithNegativeNumber() {

        int actual = calculator.get().divide(-20, 5);

        TestLogger.verifyResult(
                "a = -20, b = 5",
                -4,
                actual
        );
    }

    // ==============================
    // EXPECTED EXCEPTION TEST
    // ==============================

    @Test(
            groups = "negative",
            expectedExceptions = ArithmeticException.class
    )
    public void verifyDivisionByZero() {

        System.out.println("INPUT     : a = 10, b = 0");
        System.out.println("EXPECTED  : ArithmeticException");

        calculator.get().divide(10, 0);
    }
}
