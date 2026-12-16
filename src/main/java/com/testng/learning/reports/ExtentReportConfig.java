
package com.testng.learning.reports;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Files;
import java.nio.file.Path;

public final class ExtentReportConfig {

    private ExtentReportConfig() {
        // Prevent object creation
    }

    public static ExtentSparkReporter createSparkReporter() {
        try {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("target/extentReport/index.html");
            sparkReporter.config().setDocumentTitle("Calculator Automation Test Report");
            sparkReporter.config().setReportName("Calculator Test Execution Report");
            return sparkReporter;
        } catch (Exception exception) {
            throw new RuntimeException("Unable to configure Extent Spark Reporter", exception);
        }
    }
}
