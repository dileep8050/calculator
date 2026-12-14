
package com.testng.learning.tests;

import com.testng.learning.base.BaseTest;
import com.testng.learning.dataproviders.CalculatorDataProvider;
import com.testng.learning.utils.TestLogger;
import org.testng.annotations.Test;

public class AdditionTest extends BaseTest {

    // ==============================
    // POSITIVE TEST CASE
    // ==============================

    @Test(groups = "positive")
    public void verifyAddition() {

        int actual = calculator.get().add(10, 20);

        TestLogger.verifyResult(
                "a = 10, b = 20",
                30,
                actual
        );
    }

    // ==============================
    // NEGATIVE TEST CASE
    // ==============================

    @Test(groups = "negative")
    public void verifyAdditionWithNegativeNumbers() {

        int actual = calculator.get().add(-10, -20);

        TestLogger.verifyResult(
                "a = -10, b = -20",
                -30,
                actual
        );
    }

    // ==============================
    // DATA-DRIVEN TEST
    // ==============================

    @Test(
            groups = "positive",
            dataProvider = "additionData",
            dataProviderClass = CalculatorDataProvider.class
    )
    public void verifyAdditionWithDataProvider(
            int a,
            int b,
            int expected) {

        int actual = calculator.get().add(a, b);

        TestLogger.verifyResult(
                "a = " + a + ", b = " + b,
                expected,
                actual
        );
    }
}
