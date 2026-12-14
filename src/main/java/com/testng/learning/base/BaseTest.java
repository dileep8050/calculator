
package com.testng.learning.base;

import com.calculator.Calculator;
import com.testng.learning.reports.ExtentTestManager;
import com.testng.learning.utils.TestLogger;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

public class BaseTest {

    protected final ThreadLocal<Calculator> calculator = new ThreadLocal<>();
    private final ThreadLocal<Long> startTime = new ThreadLocal<>();

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {

        // Create ExtentTest before writing any logs
        ExtentTestManager.createTest(
                method.getName()
                        + " | Thread ID: "
                        + Thread.currentThread().threadId()
        );

        calculator.set(new Calculator());
        startTime.set(System.nanoTime());

        TestLogger.logInfo("================================================");
        TestLogger.logInfo("THREAD ID : " + Thread.currentThread().threadId());
        TestLogger.logInfo("TEST CASE : " + method.getName());
        TestLogger.logInfo("SETUP     : Calculator initialized");
        TestLogger.logInfo("================================================");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        try {
            Long start = startTime.get();

            if (start != null) {
                double duration =
                        (System.nanoTime() - start) / 1_000_000_000.0;

                TestLogger.logInfo(
                        String.format("DURATION  : %.3f seconds", duration)
                );
            }

            TestLogger.logInfo("CLEANUP   : Calculator reference cleared");

            if (result.getStatus() == ITestResult.SUCCESS) {
                ExtentTestManager.getTest().pass("STATUS: PASS");

            } else if (result.getStatus() == ITestResult.FAILURE) {
                ExtentTestManager.getTest().fail(result.getThrowable());

            } else if (result.getStatus() == ITestResult.SKIP) {
                ExtentTestManager.getTest().skip(
                        "STATUS: SKIP - " + result.getThrowable()
                );
            }

            TestLogger.logInfo("================================================");

        } finally {
            calculator.remove();
            startTime.remove();
            ExtentTestManager.removeTest();
        }
    }
}
