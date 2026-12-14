
package com.testng.learning.reports;

import com.aventstack.extentreports.ExtentTest;

public final class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    private ExtentTestManager() {
        // Prevent object creation
    }

    // Create a separate ExtentTest for each test invocation
    public static void createTest(String testName) {

        ExtentTest test =
                ExtentReportManager.getInstance().createTest(testName);

        extentTest.set(test);
    }

    // Get current thread's ExtentTest
    public static ExtentTest getTest() {

        ExtentTest test = extentTest.get();

        if (test == null) {
            throw new IllegalStateException(
                    "ExtentTest is not initialized for current thread"
            );
        }

        return test;
    }

    // Remove current thread's ExtentTest reference
    public static void removeTest() {
        extentTest.remove();
    }
}
