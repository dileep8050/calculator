
package com.testng.learning.dataproviders;

import org.testng.annotations.DataProvider;

public class CalculatorDataProvider {

    @DataProvider(name = "additionData")
    public static Object[][] additionDataProvider() {

        return new Object[][]{
                {10, 20, 30},
                {5, 5, 10},
                {100, 200, 300},
                {-10, -20, -30},
                {0, 0, 0}
        };
    }
}
