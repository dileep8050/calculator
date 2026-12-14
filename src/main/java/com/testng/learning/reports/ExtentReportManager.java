
package com.testng.learning.reports;

import com.aventstack.extentreports.ExtentReports;

public final class ExtentReportManager {

    private static ExtentReports extentReports;

    private ExtentReportManager() {
        // Prevent object creation
    }

    // Initialize a single shared ExtentReports instance
    public static synchronized ExtentReports getInstance() {

        if (extentReports == null) {

            extentReports = new ExtentReports();

            extentReports.attachReporter(
                    ExtentReportConfig.createSparkReporter()
            );

            extentReports.setSystemInfo("Application", "Calculator");
            extentReports.setSystemInfo("Framework", "TestNG");
            extentReports.setSystemInfo("Language", "Java 21");
            extentReports.setSystemInfo("Execution", "Parallel");
        }

        return extentReports;
    }

    // Flush report after complete test execution
    public static synchronized void flushReport() {

        if (extentReports != null) {
            extentReports.flush();
        }
    }
}
