
package com.testng.learning.runner;

import org.testng.TestNG;

import java.util.List;

public class CalculatorTestRunner {

    public static void main(String[] args) {

        TestNG testNG = new TestNG();

        testNG.setTestSuites(
                List.of("custom_testng.xml")
        );

        testNG.setUseDefaultListeners(true);

        testNG.run();
    }
}
