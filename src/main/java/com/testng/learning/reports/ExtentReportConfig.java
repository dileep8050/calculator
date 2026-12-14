
package com.testng.learning.reports;

import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Files;
import java.nio.file.Path;

public final class ExtentReportConfig {

    private static final String REPORT_DIRECTORY = "test-output";
    private static final String REPORT_FILE = "ExtentReport.html";

    private ExtentReportConfig() {
        // Prevent object creation
    }

    public static ExtentSparkReporter createSparkReporter() {

        try {
            Files.createDirectories(Path.of(REPORT_DIRECTORY));

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(
                            REPORT_DIRECTORY + "/" + REPORT_FILE
                    );

            sparkReporter.config().setDocumentTitle(
                    "Calculator Automation Test Report"
            );

            sparkReporter.config().setReportName(
                    "Calculator Test Execution Report"
            );

            return sparkReporter;

        } catch (Exception exception) {
            throw new RuntimeException(
                    "Unable to configure Extent Spark Reporter",
                    exception
            );
        }
    }
}
