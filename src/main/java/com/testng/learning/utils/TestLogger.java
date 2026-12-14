
package com.testng.learning.utils;

import com.testng.learning.reports.ExtentTestManager;
import org.testng.Assert;

public final class TestLogger {

    private TestLogger() {
        // Prevent object creation
    }

    // ==============================
    // INFO LOGGING
    // ==============================

    public static void logInfo(String message) {

        String logMessage =
                "[THREAD ID: " + Thread.currentThread().threadId()
                        + "] " + message;

        System.out.println(logMessage);

        ExtentTestManager.getTest().info(logMessage);
    }

    // ==============================
    // RESULT VERIFICATION
    // ==============================

    public static void verifyResult(
            String input,
            int expected,
            int actual) {

        logInfo("INPUT    : " + input);
        logInfo("EXPECTED : " + expected);
        logInfo("ACTUAL   : " + actual);

        Assert.assertEquals(actual, expected);
    }
}
