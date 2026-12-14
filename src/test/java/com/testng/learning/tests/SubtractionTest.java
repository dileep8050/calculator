
package com.testng.learning.tests;

import com.testng.learning.base.BaseTest;
import com.testng.learning.utils.TestLogger;
import org.testng.annotations.Test;

public class SubtractionTest extends BaseTest {

    // ==============================
    // POSITIVE TEST CASE
    // ==============================

    @Test(groups = "positive")
    public void verifySubtraction() {

        int actual = calculator.get().subtract(20, 10);

        TestLogger.verifyResult(
                "a = 20, b = 10",
                10,
                actual
        );
    }

    // ==============================
    // NEGATIVE TEST CASE
    // ==============================

    @Test(groups = "negative")
    public void verifySubtractionWithNegativeResult() {

        int actual = calculator.get().subtract(10, 20);

        TestLogger.verifyResult(
                "a = 10, b = 20",
                -10,
                actual
        );
    }
}
