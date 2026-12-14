
package com.testng.learning.tests;

import com.testng.learning.base.BaseTest;
import com.testng.learning.utils.TestLogger;
import org.testng.annotations.Test;

public class MultiplicationTest extends BaseTest {

    // ==============================
    // POSITIVE TEST CASE
    // ==============================

    @Test(groups = "positive")
    public void verifyMultiplication() {

        int actual = calculator.get().multiply(10, 5);

        TestLogger.verifyResult(
                "a = 10, b = 5",
                50,
                actual
        );
    }

    // ==============================
    // NEGATIVE TEST CASE
    // ==============================

    @Test(groups = "negative")
    public void verifyMultiplicationWithNegativeNumber() {

        int actual = calculator.get().multiply(-10, 5);

        TestLogger.verifyResult(
                "a = -10, b = 5",
                -50,
                actual
        );
    }
}
