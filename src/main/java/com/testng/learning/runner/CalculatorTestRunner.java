
package com.testng.learning.runner;

import org.testng.TestNG;

import java.util.List;

public class CalculatorTestRunner {

    public static void main(String[] args) {

        TestNG testNG = new TestNG();

        testNG.setTestSuites(
                List.of("testng.xml")
        );

        testNG.run();
    }
}
